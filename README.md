# Hugging Face Inference API (GPT-OSS-20B) with Java

This is a simple Java console application that connects to the **Hugging Face Inference API**, sends the prompt  
`"once upon a time"` to the **gpt-oss-20b** model, and prints the generated output.

---

## Features
- Connects to Hugging Face Inference API.
- Sends a text prompt (`"once upon a time"`).
- Receives and prints the model’s generated completion.
- Minimal console-based implementation.

---

## Prerequisites
- **Java 21+** (recommended: OpenJDK 21 or higher).
- A **Hugging Face account** with an API token.
- Internet connection.

---

## Setup

1. **Clone this repository**
   ```bash
   git clone https://github.com/your-username/java-hf-gpt-oss20b.git
   cd java-hf-gpt-oss20b
   ```

2. **Set your Hugging Face API token**

   Export the token as an environment variable (recommended):

   ```bash
   export HF_API_TOKEN=your_huggingface_api_token
   ```

   Or set it directly in the code (not recommended for production).

3. **Build the project**

   ```bash
   ./gradlew build
   ```

4. **Run the app:**

    You can use the run_app.bat file.

---

## Example Output

```
Sending to Hugging Face prompt: once upon a time

Model response:
Once upon a time, in a land far away, there lived a...
```

---

## Project Structure

```
.
├── src
│   └── HuggingFaceInference.java      # Entry point
├── build                # the jar
└── README.md
```

---

## Notes

* You can modify the prompt directly in `HuggingFaceInference.java`.
* For more models, check [Hugging Face Models](https://huggingface.co/models).
* API rate limits apply depending on your Hugging Face account plan.

---

## License

MIT License. See [LICENSE](LICENSE) for details.