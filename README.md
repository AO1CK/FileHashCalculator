# 文件哈希值计算器 (FileHashCalculator)

一个基于Java Swing开发的图形化文件哈希值计算工具。

## 功能特性

- 支持多种哈希算法：MD5、SHA-1、SHA-256、SHA-384、SHA-512
- 图形化用户界面，操作简单直观
- 实时显示文件大小和计算耗时
- 支持复制计算结果到剪贴板
- 进度条显示计算状态

## 系统要求

- Java 8 或更高版本
- Windows/Linux/macOS 操作系统

## 使用方法

1. 运行程序：`java -jar FileHashCalculator.jar`
2. 点击"选择文件"按钮，选择要计算的文件
3. 选择哈希算法（默认为SHA-256）
4. 点击"计算哈希值"按钮
5. 查看计算结果，可点击"复制结果"按钮将结果复制到剪贴板

## 项目结构

```
FileHashCalculator/
├── src/main/java/
│   ├── FileHashCalculator.java      # 主程序入口
│   ├── model/
│   │   └── HashResult.java          # 哈希结果模型
│   ├── util/
│   │   ├── HashCalculator.java      # 哈希计算工具类
│   │   └── FileUtils.java           # 文件工具类
│   └── ui/
│       ├── MainWindow.java          # 主窗口
│       └── UIComponents.java        # UI组件工具类
├── out/artifacts/FileHashCalculator_jar/
│   └── FileHashCalculator.jar       # 编译后的JAR文件
└── README.md
```

## 技术实现

- **界面框架**: Java Swing
- **哈希算法**: Java Security MessageDigest
- **文件处理**: Java IO流
- **多线程**: Thread用于后台计算，避免UI冻结

## 编译运行

### 编译
```bash
javac -d out\production\FileHashCalculator src\main\java\*.java src\main\java\**\*.java
```

### 运行
```bash
java -cp out\production\FileHashCalculator FileHashCalculator
```

### 打包JAR
```bash
jar cfe FileHashCalculator.jar FileHashCalculator -C out\production\FileHashCalculator .
```

## 作者

张丁予
