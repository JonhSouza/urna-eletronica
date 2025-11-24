# 🗳️ Sistema de Urna Eletrônica Acadêmica

> **Status do Projeto:** ✅ Concluído (Versão Gold Master)

Este projeto é uma simulação Full-Stack de uma Urna Eletrônica, desenvolvida para eleições acadêmicas. O sistema replica a experiência da votação brasileira (feedback visual e sonoro), garantindo segurança, sigilo do voto e integridade do processo eleitoral através de travas lógicas e persistência de dados.

---

## 📸 Visão Geral das Funcionalidades

### 1. Para o Eleitor (Frontend)
- **Interface Fiel:** Layout inspirado na urna real, com teclado numérico e tela de confirmação.
- **Feedback Sonoro:** O famoso "Pirililili" é executado após a confirmação do voto com sucesso.
- **Trava de Segurança:** O teclado permanece bloqueado até que uma matrícula válida seja inserida e verificada no servidor.
- **Prevenção de Voto Duplo:** O sistema valida em tempo real se a matrícula já registrou um voto.
- **Voto Secreto:** A tabela de votos não possui vínculo com a tabela de eleitores.

### 2. Para o Fiscal (Administrativo)
- **Apuração em Tempo Real:** Painel protegido por senha (`admin123`) que exibe a contagem exata no momento.
- **Logs de Auditoria:** O banco registra quem votou (sem dizer em quem) e o voto (sem dizer de quem).

### 3. Para o Público (Dashboard Anti-Viés)
- **Painel de Telão:** Uma página visual (`/dashboard.html`) para exibição em projetores/cantina.
- **Sistema de Delay:** Para evitar o "efeito manada" (alunos votarem em quem está ganhando), o painel público possui um **atraso programado de 1 minuto** na atualização dos dados. O aluno vê o gráfico, mas não vê o voto do colega anterior ser computado instantaneamente.

---

## 🛠️ Tecnologias Utilizadas

| Camada | Tecnologia |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3, Spring Data JPA |
| **Frontend** | HTML5, CSS3, JavaScript (Vanilla - Sem frameworks) |
| **Banco de Dados** | MySQL 8 |
| **Build Tool** | Maven |

---

## 💾 Estrutura do Banco de Dados

O sistema utiliza o Hibernate (`ddl-auto=update`) para gerenciar automaticamente o esquema do banco.
- **Tabela `candidatos`**: Armazena número, nome do professor, nome do vice e referência da foto.
- **Tabela `eleitores`**: Armazena as matrículas que já votaram (para bloqueio).
- **Tabela `votos`**: Armazena o número votado e o timestamp. **Não contém a matrícula.**

---

## 🚀 COMO EXECUTAR (Guia Passo a Passo)

### Pré-requisitos
1. **Java JDK 17** ou superior instalado.
2. **MySQL** instalado e rodando na porta `3306`.

### Passo 1: Preparar o Banco de Dados
Acesse seu MySQL (via Workbench ou Terminal) e execute apenas o comando de criação do banco. Não é necessário criar tabelas.

```sql
CREATE DATABASE urna_eletronica;

Com certeza! Aqui está o conteúdo completo do README.md formatado em Markdown, pronto para copiar e colar no seu arquivo:

Markdown

# 🗳️ Sistema de Urna Eletrônica Acadêmica

> **Status do Projeto:** ✅ Concluído (Versão Gold Master)

Este projeto é uma simulação Full-Stack de uma Urna Eletrônica, desenvolvida para eleições acadêmicas. O sistema replica a experiência da votação brasileira (feedback visual e sonoro), garantindo segurança, sigilo do voto e integridade do processo eleitoral através de travas lógicas e persistência de dados.

---

## 📸 Visão Geral das Funcionalidades

### 1. Para o Eleitor (Frontend)
- **Interface Fiel:** Layout inspirado na urna real, com teclado numérico e tela de confirmação.
- **Feedback Sonoro:** O famoso "Pirililili" é executado após a confirmação do voto com sucesso.
- **Trava de Segurança:** O teclado permanece bloqueado até que uma matrícula válida seja inserida e verificada no servidor.
- **Prevenção de Voto Duplo:** O sistema valida em tempo real se a matrícula já registrou um voto.
- **Voto Secreto:** A tabela de votos não possui vínculo com a tabela de eleitores.

### 2. Para o Fiscal (Administrativo)
- **Apuração em Tempo Real:** Painel protegido por senha (`admin123`) que exibe a contagem exata no momento.
- **Logs de Auditoria:** O banco registra quem votou (sem dizer em quem) e o voto (sem dizer de quem).

### 3. Para o Público (Dashboard Anti-Viés)
- **Painel de Telão:** Uma página visual (`/dashboard.html`) para exibição em projetores/cantina.
- **Sistema de Delay:** Para evitar o "efeito manada" (alunos votarem em quem está ganhando), o painel público possui um **atraso programado de 1 minuto** na atualização dos dados. O aluno vê o gráfico, mas não vê o voto do colega anterior ser computado instantaneamente.

---

## 🛠️ Tecnologias Utilizadas

| Camada | Tecnologia |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3, Spring Data JPA |
| **Frontend** | HTML5, CSS3, JavaScript (Vanilla - Sem frameworks) |
| **Banco de Dados** | MySQL 8 |
| **Build Tool** | Maven |

---

## 💾 Estrutura do Banco de Dados

O sistema utiliza o Hibernate (`ddl-auto=update`) para gerenciar automaticamente o esquema do banco.
- **Tabela `candidatos`**: Armazena número, nome do professor, nome do vice e referência da foto.
- **Tabela `eleitores`**: Armazena as matrículas que já votaram (para bloqueio).
- **Tabela `votos`**: Armazena o número votado e o timestamp. **Não contém a matrícula.**

---

## 🚀 COMO EXECUTAR (Guia Passo a Passo)

### Pré-requisitos
1. **Java JDK 17** ou superior instalado.
2. **MySQL** instalado e rodando na porta `3306`.

### Passo 1: Preparar o Banco de Dados
Acesse seu MySQL (via Workbench ou Terminal) e execute apenas o comando de criação do banco. Não é necessário criar tabelas.

```sql
CREATE DATABASE urna_eletronica;
Passo 2: Executar a Aplicação (.JAR)
Este é o método recomendado para apresentação, pois não requer IDE instalada.

Navegue até a pasta onde está o arquivo urna.jar.

Abra o terminal (CMD/PowerShell) nesta pasta.

Execute o comando abaixo, substituindo pela senha do seu MySQL local:

Bash

java -jar urna.jar --spring.datasource.password=SUA_SENHA_AQUI
Nota: Se o seu usuário do banco não for root, adicione também: --spring.datasource.username=SEU_USUARIO

Passo 3: Acessar o Sistema
Após aparecer a mensagem "Started UrnaEletronicaApplication", acesse:

🗳️ Votação: http://localhost:8080

📊 Dashboard Público: http://localhost:8080/dashboard.html

💻 Para Desenvolvedores (Rodando o Código Fonte)
Se você deseja clonar e editar o projeto:

Clone o repositório:

Bash

git clone [https://github.com/SEU_USER/urna-eletronica.git](https://github.com/SEU_USER/urna-eletronica.git)
Importe na IDE: Abra o projeto no IntelliJ IDEA, Eclipse ou VS Code.

Configure o Banco: Edite o arquivo src/main/resources/application.properties se desejar fixar a senha localmente.

Instale Dependências e Rode:

Bash

./mvnw spring-boot:run
❓ Solução de Problemas Comuns
Erro: "Port 8080 was already in use"

Causa: Existe outra instância da urna rodando.

Solução: Feche o terminal anterior ou mate o processo java.exe no Gerenciador de Tarefas.

Erro: Os candidatos não aparecem na urna

Causa: O banco de dados pode estar sujo ou a carga inicial falhou.

Solução: No MySQL, execute TRUNCATE TABLE candidatos; e reinicie a aplicação. O sistema recriará os candidatos automaticamente.

Erro: Conexão recusada com o Banco

Causa: Senha incorreta ou MySQL desligado.

Solução: Verifique se o serviço do MySQL está rodando e se a senha passada no comando -jar está correta.

👨‍💻 Autores
Desenvolvido por Jônathas Felipe da Silva Souza, Geraldo Viana e Rafael Pessoa para a disciplina de Análise de Dados e Big Data.