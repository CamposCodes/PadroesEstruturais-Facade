# Facade — Sistema de Preparação de Bebidas em Cafeteria

<p align="center">
	<a href="https://www.ufjf.br/" rel="noopener">
		<img width=261 height=148 src="https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Logo_da_UFJF.png/640px-Logo_da_UFJF.png" alt="Logo UFJF">
	</a>
</p>

<h3 align="center">DCC078-2025.3-A — Aspectos Avançados em Engenharia de Software (UFJF/ICE)</h3>

---

## 📝 Sumário
- [Sobre](#sobre)
- [Diagrama de Classe](#diagrama)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Exemplo de Uso](#exemplo)
- [Como Executar e Testes](#testes)
- [Autor](#autor)

## 🧐 Sobre <a name="sobre"></a>
> **Disciplina:** DCC078 – Aspectos Avançados em Engenharia de Software   </br>
> **Projeto:** Demonstração do padrão Facade em um sistema de preparação de bebidas   </br>
> **Docente:** Prof. Marco Antônio Pereira Araújo  </br>
> **Data de entrega:** 07/12/2025   </br>
> **Aluno:** [Gabriel Campos Lima Alves](#autor)  </br>

### Padrão Facade
Implementação do padrão **Facade** aplicada a um sistema de preparação de bebidas em cafeteria. O foco é fornecer uma interface simplificada para um conjunto complexo de subsistemas, sem expor sua estrutura interna. Demonstra:
- Uma interface unificada (`BebidaFacade`) para coordenação de múltiplos subsistemas
- Encapsulamento da complexidade de preparação de bebidas
- Abstração das etapas de processamento (Moagem, Xarope, Complementos)
- Separação clara entre a interface pública e a implementação interna
- Flexibilidade na adição de novas etapas sem impacto no código cliente
- Padrão Singleton para gerenciamento de etapas

Também há uma interface web de demonstração interativa incluída: [Interface de Demonstração](https://camposcodes.github.io/PadroesEstruturais-Facade/)
<p align="center">
	<img src="./screenshot.png" alt="Captura da interface - Demonstração Facade" width="900" />
</p>

## 📐 Diagrama de Classe <a name="diagrama"></a>
O diagrama abaixo representa a arquitetura do projeto, enfatizando o padrão **Facade** como interface simplificada:

<p align="center">
	<img src="./Facade.png" alt="Diagrama de Classe - Facade" width="800"/>
</p>

## 🚀 Funcionalidades <a name="funcionalidades"></a>
### Sistema de Preparação de Bebidas
- **Bebida**: Classe que representa uma bebida a ser preparada
- **BebidaFacade**: Façade que coordena todos os subsistemas de preparação
- **Etapa**: Classe abstrata que define o padrão para etapas de processamento
- **Moagem, Xarope, Complementos**: Implementações Singleton das etapas

### Características das Etapas
- Registro de bebidas com erro em cada etapa
- Validação centralizada através da Façade
- Padrão Singleton para garantir única instância
- Herança de classe abstrata para padronização
- Getters e setters para manipulação de dados

### Recursos
- ✅ Implementação completa do padrão Facade
- ✅ Encapsulamento de múltiplos subsistemas (Moagem, Xarope, Complementos)
- ✅ Interface `BebidaFacade` centralizada para coordenação
- ✅ Padrão Singleton para garantir única instância de cada etapa
- ✅ Validação sequencial de erros em etapas de preparação
- ✅ Código desacoplado e flexível para adicionar novas etapas
- ✅ Cobertura completa de testes com JUnit 5
- ✅ Interface web interativa para demonstração prática
- ✅ 100% de sucesso nos testes automatizados

## 🛠️ Tecnologias <a name="tecnologias"></a>
- **Java 11+**
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências e build
- **HTML5/CSS3/JavaScript** - Interface web de demonstração (estilo GitHub)
- **Git** - Controle de versão

## 📊 Exemplo de Uso <a name="exemplo"></a>
```java
// Criar bebida
Bebida bebida = new Bebida();

// Registrar erros em diferentes etapas (simulação)
Moagem.getInstancia().addBebidaComErro(bebida);
Xarope.getInstancia().addBebidaComErro(bebida);
Complementos.getInstancia().addBebidaComErro(bebida);

// Usar a Façade para validar preparação
boolean resultado = bebida.preparar();

// A Façade coordena todas as validações internamente
if (resultado) {
    System.out.println("Bebida preparada com sucesso!");
} else {
    System.out.println("Erro na preparação da bebida");
}
```

**Saída esperada sem Façade (complexa):**
```java
// Cliente precisa conhecer e coordenar 3 subsistemas
if (Moagem.getInstancia().verificarBebidaComErro(bebida) ||
    Xarope.getInstancia().verificarBebidaComErro(bebida) ||
    Complementos.getInstancia().verificarBebidaComErro(bebida)) {
    // erro
}
// Resultado: Complexo e acoplado
```

**Saída esperada com Façade (simples):**
```
✓ Moagem OK - Grãos moídos perfeitamente
✓ Xarope OK - Sabor adicionado com sucesso
✓ Complementos OK - Leite e açúcar adicionados

✓ BEBIDA PREPARADA COM SUCESSO!
Resultado: true - Sem erros
```

## 🧪 Como Executar e Testes <a name="testes"></a>
### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+
- Python 3 (para servidor web local - opcional)

### Comandos
```bash
# Compilar o projeto
mvn clean compile

# Executar todos os testes
mvn test

# Executar teste específico (exemplo)
mvn test -Dtest=padroesestruturais.facade.cafeteria.BebidaTest

# Empacotar
mvn package

# Executar servidor web para interface (em outro terminal)
python3 -m http.server 8000
```

### Testes Inclusos
- **BebidaTest**: Testes unitários cobrindo:
  - Validação de erro na etapa de Moagem
  - Validação de erro na etapa de Xarope
  - Validação de erro na etapa de Complementos
  - Validação de preparação sem erros
  - Coordenação correta da Façade entre subsistemas

Total: 4 testes unitários com cobertura completa do padrão Facade

**Resultado dos testes:**
```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## 👨‍💻 Autor <a name="autor"></a>
**Gabriel Campos Lima Alves**
Matrícula: 202176005
Email: campos.gabriel@estudante.ufjf.br
GitHub: [@CamposCodes](https://github.com/CamposCodes)

---

*Projeto de uso acadêmico exclusivo para a disciplina DCC078 - UFJF*
