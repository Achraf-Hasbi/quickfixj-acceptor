# ⚡ FIX Acceptor · Java + Spring Boot + QuickFIX/J

This repo shows how to spin up a **FIX Acceptor** using **Java 21**, **Spring Boot 3.5.5**, and **QuickFIX/J**.  
It’s part of the series _“Building a Trading System with Java and Spring Boot”_ → check the [Medium tutorial](https://medium.com/@achrafhasbi_44380/fix-protocol-building-a-trading-system-using-java-and-spring-boot-part-1-a76254a5f937).

The Acceptor handles receiving & sending messages to an Initiator.

For testing we use the Initiator mock [Banzai](http://fiximulator.org/). 🖥️

---

## 🛠 Prereqs

- ☕ **Java 21**
- 📦 **Maven Wrapper** (already included, no need to install Maven)
- 🎛️ **Banzai** (grab it from [fiximulator.org](http://fiximulator.org/))

---

## ⚙️ Quickstart

```bash
# 1. Clone the repo
git clone https://github.com/Achraf-Hasbi/quickfixj-acceptor.git
cd quickfixj-acceptor

# 2. Fire up Banzai
add ResetOnLogon=Y in config/banai.cfg
java -jar ./dist/banzai.jar


# 3. Launch the Initiator
./mvnw spring-boot:run