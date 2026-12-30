# Training Projects

> **000 · Prácticas y exploraciones** | AlthausDev

Laboratorio personal de programación y archivo de aprendizaje. Reúne ejercicios independientes, prototipos y pruebas de concepto realizados en distintas etapas de formación y exploración técnica. No es una aplicación única ni un producto destinado a producción.

## Catálogo

| Área | Contenido | Herramientas |
| --- | --- | --- |
| [Android-Kotlin](Android-Kotlin/) | Compose, navegación, RecyclerView, intents, Room y ejercicios de interfaz | Android Studio, Kotlin, Gradle |
| [Angular](Angular/) | ANTP-products: práctica de frontend | Node.js, npm, Angular CLI |
| [Blazor](Blazor/) | TODO V2: solución con cliente, servidor, datos y contratos compartidos | .NET SDK |
| [C#-GUI-Frameworks](C%23-GUI-Frameworks/) | WPF, formularios, componentes, reflexión, navegación y Blazor Server | Visual Studio, .NET SDK |
| [Java](Java/) | Control de tráfico aéreo, Fibonacci, anagramas, palíndromos, caracteres únicos y lambdas | JDK, Maven |
| [Python](Python/) | Espacio histórico de aprendizaje (conservado en el historial) | Python |

## Uso

```bash
git clone https://github.com/AlthausDev/000-TrainingProjects.git
cd 000-TrainingProjects
```

Cada ejercicio tiene su propio contexto y requisitos. Consulta su manifiesto de dependencias antes de seleccionar el SDK o entorno. No existe una compilación global.

### Angular

```bash
cd Angular/ANTP-products
npm ci
npm run build
npm start
```

### Java

Desde el directorio de un ejercicio que contenga `pom.xml`:

```bash
mvn clean verify
```

### .NET y Android

Abre la solución o proyecto correspondiente con Visual Studio o Android Studio. Restaura las dependencias y comprueba la versión del SDK indicada por el proyecto. Los ejercicios WPF requieren Windows. Los servicios que utilizan bases de datos necesitan configuración local propia; no utilices credenciales reales en el repositorio.

## Conservación histórica

Este repositorio se conserva principalmente por su historial de commits y su valor como registro de aprendizaje. La limpieza del árbol actual no reescribe el historial: los estados anteriores siguen disponibles mediante Git. No se garantiza soporte activo de cada ejercicio.

## Calidad y mantenimiento

- [Validación Angular](https://github.com/AlthausDev/000-TrainingProjects/actions/workflows/antp-angular-validation.yml) y [CI Blazor Server](https://github.com/AlthausDev/000-TrainingProjects/actions/workflows/blazor-server-ci.yml) cubren módulos concretos, no el catálogo completo.
- Dependabot supervisa los manifiestos npm y NuGet configurados.
- Los ejercicios históricos pueden conservar versiones antiguas; no se presupone que todos compilen con el SDK más reciente.
- Se priorizan correcciones reproducibles, claridad y separación de responsabilidades frente a modernizaciones indiscriminadas.
- Los artefactos de compilación, cachés y configuración personal del IDE no deben incorporarse al control de versiones.

## Autoría y licencia

Sam Althaus / AlthausDev. Consulta la [licencia de atribución](LICENSE) antes de reutilizar el contenido. Las dependencias y materiales de terceros conservan sus propias licencias.
