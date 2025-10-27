# 🧩 Padrão de Projeto State - Controle de Pedidos

## 👩‍💻 Autora

**Maria Clara Ribeiro de Menezes**

---

## 🏗️ Sobre o Projeto

Este projeto implementa o **padrão de projeto comportamental State**
---

## 💡 Funcionamento

- A classe **Pedido** mantém uma referência para o **estado atual**.
- Cada **estado concreto** (como `PedidoEstadoNovo`, `PedidoEstadoPago`, `PedidoEstadoEnviado`, `PedidoEstadoEntregue` e `PedidoEstadoCancelado`) implementa a interface **`PedidoEstado`**, definindo o comportamento de ações como **pagar**, **enviar**, **entregar** e **cancelar**.
- Quando o estado muda, o **comportamento do objeto Pedido também muda dinamicamente**, sem a necessidade de condicionais complexas (`if`/`switch`).

---

## 📌 Exemplo de Execução

1. Um pedido é criado no estado **Novo**.
2. Ao chamar o método `pagar()`, ele muda para o estado **Pago**.
3. Em seguida, o método `enviar()`


## 📌 Diagrama de Classes

![Diagrama UML](DiagramaDeClasses.png)