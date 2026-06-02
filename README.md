# Cofre de Senhas e Credenciais

Projeto JavaFX com JDBC para cadastrar, consultar, atualizar e excluir credenciais de Web, Servidor e Banco de Dados.

## Tecnologias

- Java 17+
- JavaFX
- JDBC
- SQLite
- Maven

## Requisitos

Antes de rodar, verifique se voce tem:

- Java instalado
- Maven instalado

Comandos para conferir:

```bash
java -version
mvn -version
```

## Como executar

Clone o repositorio:

```bash
git clone https://github.com/Sahnms/projeto-credencialsenhasjava.git
cd projeto-credencialsenhasjava
```

Execute a aplicacao:

```bash
mvn javafx:run
```

O banco SQLite sera criado automaticamente em:

```text
data/cofre.db
```

## Como usar

1. Escolha o tipo de credencial: Web, Servidor ou Banco de Dados.
2. Preencha titulo, usuario e senha.
3. Complete o campo especifico do tipo escolhido:
   - Web: URL iniciando com `https://`
   - Servidor: IP e protocolo
   - Banco de Dados: SGBD e porta
4. Clique em `Salvar`.
5. Selecione uma linha na tabela para editar ou excluir.

## O que demonstrar na apresentacao

1. **POO:** `Credencial` e uma classe abstrata com atributos comuns, e `CredencialWeb`, `CredencialServidor` e `CredencialBancoDados` especializam o comportamento.
2. **Metodos abstratos:** cada subtipo implementa `validarDadosEspecificos()`.
3. **Encapsulamento:** a senha e privada e nao fica exposta como atributo publico.
4. **JDBC:** `CredencialDAO` realiza CRUD completo usando `PreparedStatement`.
5. **Seguranca logica:** a senha e transformada com Base64 antes de ir para o banco. A tela mostra a senha descriptografada para o usuario e a senha criptografada armazenada no banco.
6. **JavaFX:** a tela usa `PasswordField`, validacao em tempo real e formulario dinamico por tipo de credencial.

## Consulta manual do banco

Depois de cadastrar uma credencial:

```bash
sqlite3 data/cofre.db "SELECT titulo, usuario, senha_criptografada FROM credenciais;"
```

A coluna `senha_criptografada` nao deve mostrar a senha em texto claro.

## Estrutura principal

```text
src/main/java/br/com/cofre
├── MainApp.java
├── dao
├── model
├── security
├── service
└── ui
```
