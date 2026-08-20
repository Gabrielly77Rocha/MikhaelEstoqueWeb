document.addEventListener("DOMContentLoaded", function () {

    const API = "http://localhost:8081/api";

    // LOGIN
    const formLogin = document.getElementById("formLogin");

    if (formLogin) {
        formLogin.addEventListener("submit", function (event) {
            event.preventDefault();

            const usuario = document.getElementById("usuario").value.trim();
            const senha = document.getElementById("senha").value.trim();
            const mensagemErro = document.getElementById("mensagemErro");

            if (usuario === "" || senha === "") {
                mensagemErro.textContent = "Preencha usuário e senha.";
                return;
            }

            window.location.href = "dashboard.html";
        });
    }

    // =========================
    // CLIENTES
    // =========================

    const formCliente = document.getElementById("formCliente");
    const tabelaClientes = document.getElementById("tabelaClientes");

    if (tabelaClientes) {
        carregarClientes();
    }

    async function carregarClientes() {
        try {
            const resposta = await fetch(`${API}/clientes`);
            const clientes = await resposta.json();

            tabelaClientes.innerHTML = "";

            clientes.forEach(cliente => {
                tabelaClientes.innerHTML += `
                    <tr>
                        <td>${cliente.nome}</td>
                        <td>${cliente.email}</td>
                        <td>${cliente.telefone}</td>
                    </tr>
                `;
            });

        } catch (erro) {
            console.error("Erro ao carregar clientes:", erro);
        }
    }

    if (formCliente) {
        formCliente.addEventListener("submit", async function (event) {
            event.preventDefault();

            const nome = document.getElementById("nomeCliente").value.trim();
            const email = document.getElementById("emailCliente").value.trim();
            const telefone = document.getElementById("telefoneCliente").value.trim();

            const mensagem = document.getElementById("mensagemCliente");

            if (nome === "" || email === "" || telefone === "") {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Preencha todos os campos.";
                return;
            }

            try {
                const resposta = await fetch(`${API}/clientes`, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        nome: nome,
                        email: email,
                        telefone: telefone
                    })
                });

                if (!resposta.ok) {
                    const erro = await resposta.text();
                    mensagem.style.color = "#b00020";
                    mensagem.textContent = erro;
                    return;
                }

                mensagem.style.color = "#006600";
                mensagem.textContent = "Cliente cadastrado com sucesso.";

                formCliente.reset();
                carregarClientes();

            } catch (erro) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Erro ao conectar com o servidor.";
            }
        });
    }

    // =========================
    // PRODUTOS
    // =========================

    const formProduto = document.getElementById("formProduto");
    const tabelaProdutos = document.getElementById("tabelaProdutos");

    if (tabelaProdutos) {
        carregarProdutos();
    }

    async function carregarProdutos() {
        try {
            const resposta = await fetch(`${API}/produtos`);
            const produtos = await resposta.json();

            tabelaProdutos.innerHTML = "";

            produtos.forEach(produto => {
                tabelaProdutos.innerHTML += `
                    <tr>
                        <td>${produto.nome}</td>
                        <td>R$ ${Number(produto.valorFinal).toFixed(2).replace(".", ",")}</td>
                        <td>${produto.quantidadeEstoque}</td>
                    </tr>
                `;
            });

        } catch (erro) {
            console.error("Erro ao carregar produtos:", erro);
        }
    }

    if (formProduto) {
        formProduto.addEventListener("submit", async function (event) {
            event.preventDefault();

            const nome = document.getElementById("nomeProduto").value.trim();
            const preco = Number(document.getElementById("precoProduto").value);
            const estoque = Number(document.getElementById("estoqueProduto").value);

            const mensagem = document.getElementById("mensagemProduto");

            if (nome === "") {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Digite o nome do produto.";
                return;
            }

            if (preco <= 0) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "O preço deve ser maior que zero.";
                return;
            }

            if (estoque < 0) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "A quantidade não pode ser negativa.";
                return;
            }

            try {
                const resposta = await fetch(`${API}/produtos`, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        nome: nome,
                        preco: preco,
                        estoque: estoque
                    })
                });

                if (!resposta.ok) {
                    const erro = await resposta.text();

                    mensagem.style.color = "#b00020";
                    mensagem.textContent = erro;
                    return;
                }

                mensagem.style.color = "#006600";
                mensagem.textContent = "Produto cadastrado com sucesso.";

                formProduto.reset();
                carregarProdutos();

            } catch (erro) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Erro ao conectar com o servidor.";
            }
        });
    }

    // =========================
    // ESTOQUE
    // =========================

    const tabelaEstoque = document.getElementById("tabelaEstoque");
    const buscarProduto = document.getElementById("buscarProduto");

    if (tabelaEstoque) {
        carregarEstoque();
    }

    async function carregarEstoque() {
        try {
            const resposta = await fetch(`${API}/estoque`);
            const estoque = await resposta.json();

            tabelaEstoque.innerHTML = "";

            estoque.forEach(item => {
                tabelaEstoque.innerHTML += `
                    <tr>
                        <td>${item.nomeProduto}</td>
                        <td>Un.</td>
                        <td>${item.saldo}</td>
                    </tr>
                `;
            });

        } catch (erro) {
            console.error("Erro ao carregar estoque:", erro);
        }
    }

    if (buscarProduto) {
        buscarProduto.addEventListener("keyup", function () {

            const filtro = buscarProduto.value.toLowerCase();

            const linhas = document.querySelectorAll(
                "#tabelaEstoque tr"
            );

            linhas.forEach(function (linha) {

                const texto = linha.textContent.toLowerCase();

                if (texto.includes(filtro)) {
                    linha.style.display = "";
                } else {
                    linha.style.display = "none";
                }
            });
        });
    }

    // =========================
    // MOVIMENTAÇÕES
    // =========================

    const formMovimentacao = document.getElementById("formMovimentacao");
    const tabelaMovimentacoes = document.getElementById("tabelaMovimentacoes");

    if (tabelaMovimentacoes) {
        carregarMovimentacoes();
    }

    async function carregarMovimentacoes() {
        try {
            const resposta = await fetch(`${API}/movimentacoes`);
            const movimentacoes = await resposta.json();

            tabelaMovimentacoes.innerHTML = "";

            movimentacoes.forEach(movimentacao => {
                tabelaMovimentacoes.innerHTML += `
                    <tr>
                        <td>${movimentacao.tipo}</td>
                        <td>${movimentacao.produto}</td>
                        <td>${movimentacao.quantidade}</td>
                    </tr>
                `;
            });

        } catch (erro) {
            console.error("Erro ao carregar movimentações:", erro);
        }
    }

    if (formMovimentacao) {
        formMovimentacao.addEventListener("submit", async function (event) {
            event.preventDefault();

            const tipo = document.getElementById("tipoMovimentacao").value;
            const produto = document.getElementById("produtoMovimentacao").value.trim();
            const quantidade = Number(document.getElementById("quantidadeMovimentacao").value);

            const mensagem = document.getElementById("mensagemMovimentacao");

            if (tipo === "" || produto === "") {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Preencha todos os campos.";
                return;
            }

            if (quantidade <= 0) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "A quantidade deve ser maior que zero.";
                return;
            }

            try {
                const resposta = await fetch(`${API}/movimentacoes`, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        tipo: tipo,
                        produto: produto,
                        quantidade: quantidade
                    })
                });

                if (!resposta.ok) {
                    const erro = await resposta.text();

                    mensagem.style.color = "#b00020";
                    mensagem.textContent = erro;
                    return;
                }

                mensagem.style.color = "#006600";
                mensagem.textContent = "Movimentação registrada com sucesso.";

                formMovimentacao.reset();
                carregarMovimentacoes();

            } catch (erro) {
                mensagem.style.color = "#b00020";
                mensagem.textContent = "Erro ao conectar com o servidor.";
            }
        });
    }

});