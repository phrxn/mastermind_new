# Mastermind

Este repositório contém o website (SPA) do projeto **Mastermind**.

Consulte a pasta `images` na raiz deste repositório para visualizar capturas de tela da aplicação.

Ou assista ao vídeo para mais detalhes:
![Video Showroom](https://github.com/phrxn/phrxn/blob/master/mastermind/website_showroom.mp4)

A solução foi desenvolvida utilizando **Angular na versão 19**. A escolha dessa versão se deve ao fato de ser relativamente recente e estável, considerando que o Angular passa por mudanças frequentes entre releases, o que pode impactar significativamente suas características e funcionamento.

## Tecnologias utilizadas

- HTML
- CSS
- TypeScript

### Ferramentas

- Node.js versão 22.22 *(1)*
- Angular CLI versão 21.2.2 *(2)*
- npm versão 10.9.4

*(1) Essa versão foi escolhida por ser recente e compatível com o Angular CLI, que pode apresentar conflitos com versões diferentes do Node.js.*

*(2) Embora o Angular CLI esteja na versão 21, o projeto foi desenvolvido utilizando Angular 19.*

---

## Execução rápida

### Ferramentas necessárias

- Node.js versão 22.22
- Angular CLI 21.2.2

### Passo a passo

1. Com o Node.js instalado, abra um terminal:
   - Linux: Bash
   - Windows: **Git Bash**

2. Instale a versão 22.22 do Node.js:
```bash
nvm install 22.22
```

3. Ative a versão instalada:
```bash
nvm use 22.22
```

> Essa alteração é válida apenas para o terminal atual.

4. Instale o Angular CLI:
```bash
npm install -g @angular/cli@19
```

> Atenção ao parâmetro `-g`: ele instala o Angular CLI globalmente.
> Caso prefira uma instalação local, remova esse parâmetro.

5. Verifique a versão do Angular:
```bash
ng version
```

6. Instale as dependências do projeto:
```bash
npm install
```

7. Execute a aplicação:
```bash
ng serve
```

O website estará disponível em:
http://localhost:4200

---

> [!NOTE]
> Para o funcionamento completo da aplicação, é necessário que a API e o banco de dados estejam em execução.
> Para facilitar a configuração, existe uma opção para alterar o endereço da API na tela de login e também dentro da área de perfil.

![API change menu](https://github.com/phrxn/phrxn/blob/master/mastermind/website/api_change_address_example.png)
