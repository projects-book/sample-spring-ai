# Sample Spring AI

A hands-on walkthrough of building AI-powered applications with **Spring AI**, demonstrating integration with both **OpenAI** and **Ollama (Mistral)** as LLM providers. The project also includes a **Retrieval-Augmented Generation (RAG)** implementation using a product details knowledge base.

## Overview

This project showcases how to use Spring AI to:

- Send prompts to **OpenAI** and receive generated responses
- Run a local LLM via **Ollama** using the **Mistral** model
- Implement **RAG** (Retrieval-Augmented Generation) by grounding LLM responses in a custom knowledge base (`product-details.txt`)

All API responses were tested and verified using **Insomnia**.

## Prerequisites

- Java 17+
- Maven
- An OpenAI API key (for OpenAI integration)
- Ollama installed locally (for Mistral integration)

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/projects-book/sample-spring-ai.git
cd sample-spring-ai
```

### 2. Configure OpenAI

To use the OpenAI integration, you need to provide your API key in `application.properties`:

```properties
spring.ai.openai.api-key=<your-openai-api-key>
```

> **Important:** Never commit your actual API key to version control. Use environment variables or a secrets manager instead:
>
> ```properties
> spring.ai.openai.api-key=${OPENAI_API_KEY}
> ```
>
> Then set the environment variable before running the app:
>
> ```bash
> export OPENAI_API_KEY=sk-your-key-here
> ```

### 3. Set up Ollama (for Mistral)

Install Ollama and pull the Mistral model:

```bash
ollama pull mistral
```

Make sure Ollama is running before starting the application:

```bash
ollama serve
```

### 4. Run the application

```bash
mvn spring-boot:run
```

## OpenAI Integration

Spring AI abstracts the OpenAI API behind a clean Java interface. The project uses Spring AI's `ChatClient` to send prompts to OpenAI's models and return generated text.

**Required configuration:**

| Property | Description |
|---|---|
| `spring.ai.openai.api-key` | Your OpenAI API key — required to authenticate with the OpenAI API |

You can also configure optional properties like model name and temperature in `application.properties`:

```properties
spring.ai.openai.chat.options.model=gpt-4
spring.ai.openai.chat.options.temperature=0.7
```

## Ollama (Mistral) Integration

Ollama allows you to run open-source LLMs locally. This project uses the **Mistral** model through Ollama, providing a free, private alternative to cloud-based APIs.

Spring AI connects to the locally running Ollama instance and interacts with it using the same `ChatClient` interface used for OpenAI, making it easy to swap between providers.

## RAG — Retrieval-Augmented Generation

The project includes a RAG implementation that enhances LLM responses by grounding them in a custom knowledge base.

**How it works:**

1. The `product-details.txt` file (located in `src/main/resources/`) contains product information that serves as the knowledge base
2. When a query is received, relevant content from the product details is retrieved
3. The retrieved context is injected into the prompt sent to the LLM
4. The LLM generates a response that is informed by the actual product data, reducing hallucinations and improving accuracy

This approach is useful when you need the LLM to answer questions about domain-specific data that wasn't part of its training set.

## API Testing with Insomnia

All endpoints were tested using [Insomnia](https://insomnia.rest/). You can import the API endpoints into Insomnia or any REST client of your choice to interact with the application.

## Tech Stack

- **Spring Boot**
- **Spring AI**
- **OpenAI API**
- **Ollama + Mistral**
- **Maven**
