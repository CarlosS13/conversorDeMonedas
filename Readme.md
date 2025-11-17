# 💰 Conversor de Monedas (Java & ExchangeRate-API)

![currency-conversion-main.jpg](currency-conversion-main.jpg)

---

## 🛡️ Insignias

| Estado | Licencia | Versión de Java |
| :---: | :---: | :---: |
| [![Status](https://img.shields.io/badge/Estado-Finalizado-success)](#estado-del-proyecto) | [![License](https://img.shields.io/badge/Licencia-MIT-blue.svg)](licencia) | [![Java Version](https://img.shields.io/badge/Java-17+-orange.svg)]() |

---

## 🧭 Índice

1.  [Descripción del Proyecto](#1-descripción-del-proyecto)
2.  [Estado del Proyecto](#2-estado-del-proyecto)
3.  [Demostración de Funciones y Aplicaciones](#3-demostración-de-funciones-y-aplicaciones)
4.  [Acceso al Proyecto](#4-acceso-al-proyecto)
5.  [Tecnologías Utilizadas](#5-tecnologías-utilizadas)
6.  [Personas Desarrolladoras del Proyecto](#6-personas-desarrolladoras-del-proyecto)
7.  [Personas Contribuyentes](#7-personas-contribuyentes)
8.  [Licencia](#8-licencia)

---

## 1. Descripción del Proyecto

Este proyecto es una aplicación de consola en **Java** diseñada para realizar **conversiones de divisas en tiempo real**. Utiliza la **API de ExchangeRate-API** como fuente de datos, enfocándose en la **eficiencia** (una sola llamada a la API) y la **modularidad** del código.

### 🎯 Alcance de las Conversiones

El conversor soporta los siguientes **6 tipos de cambio**:

* Dólar Estadounidense (USD) ↔ Peso Argentino (ARS)
* Dólar Estadounidense (USD) ↔ Real Brasileño (BRL)
* Dólar Estadounidense (USD) ↔ Peso Colombiano (COP)

### 🧱 Arquitectura y Estructura

El diseño se basa en la **separación de responsabilidades** (SRP):

* **Capa de Servicio (`ConsultaApi`):** Conexión, manejo de JSON y obtención de datos.
* **Capa de Negocio (`Conversor`):** Lógica matemática y aplicación de fórmulas de conversión.
* **Capa de Presentación (`Principal`):** Orquestación del flujo, manejo del menú y formateo de la salida.

---

## 2. Estado del Proyecto

✅ **Finalizado y Funcional**

El proyecto está completo y listo para ser ejecutado. La lógica de la aplicación es estable, manejando las conversiones y los posibles errores de red y de API.

---

## 3. Demostración de Funciones y Aplicaciones

### ⚙️ Funcionalidades Clave:

* **Eficiencia de la API:** Se realiza **una sola solicitud** (`/latest/USD`) al inicio de la aplicación. Todas las conversiones posteriores se calculan internamente.
* **Manejo de JSON:** Uso de **Records anidados** (`ExchangeRateResponse` y `ValoresDeConversion`) para mapear solo la parte del JSON relevante (`conversion_rates`).
* **Salida Formateada:** Los resultados se presentan con una precisión de **dos decimales** (`String.format("%.2f", ...)`), aplicando el formato en la capa de presentación.

### 🖥️ Ejemplo de Interacción:

                Sea bienvenido/a al conversor de monedas.
                
                1) Dolar => Peso argentino
                2) Peso argentino => Dolar
                3) Dolar => Real brasileño
                4) Real brasileño => Dolar
                5) Dolar => Peso colombiano
                6) Peso colombiano => Dolar
                7) Salir
                Elija una opcion valida:

## 4. Acceso al Proyecto

Para obtener el código fuente, clone este repositorio:

```bash
git clone https://github.com/CarlosS13/conversorDeMonedas.git
````
## 5. Tecnologías Utilizadas

| Tecnología | Propósito |
| :--- | :--- |
| **Java** | Lenguaje de programación principal (JDK 17+). |
| **Google Gson** | Deserialización y mapeo del JSON a Records de Java. |
| **ExchangeRate-API** | Fuente externa de datos para las tasas de cambio. |
| **`java.net.http`** | Módulo HTTP moderno para la gestión de solicitudes y respuestas de red. |
| **Records** | Implementación de las clases de mapeo de datos de forma concisa e inmutable. |

---

## 6. Personas Desarrolladoras del Proyecto

| Nombre                | Rol | Contacto                  |
|:----------------------| :--- |:--------------------------|
| Carlos Andres Sanchez | Desarrollador(a) Principal | carloscaprari36@gmail.com |

---

## 8. Licencia

Este proyecto está liberado bajo la **Licencia MIT**.

