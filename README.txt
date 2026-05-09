# GPU Load API (Minecraft Forge Mod API)

This is the official API for the "GPU Load" mod, designed to allow other Minecraft Forge mods to easily offload computationally intensive tasks to the GPU using Compute Shaders.

## Overview
The GPU Load API provides a standardized interface for:
* Checking GPU compatibility and feature support.
* Compiling and registering custom Compute Shaders.
* Executing (dispatching) shaders on the GPU.
* Accessing GPU hardware information.

## Developer Guide

### 1. Adding Dependency
To use this API in your mod development, add the `gpu-load-API` jar to your project's dependencies.

### 2. Accessing the API
You can access the API features through the `GPULoaderAPI` entry point:

```java
IGPUComputeAPI api = GPULoaderAPI.getInstance();

if (GPULoaderAPI.isAvailable()) {
    // The GPU Load mod is installed and the API is ready.
    if (api.isSupported()) {
        // Compute Shaders are supported by the hardware.
    }
}
```

### 3. Registering and Using Shaders
```java
ResourceLocation myShaderId = new ResourceLocation("yourmod", "my_compute_shader");
String source = "... GLSL source code ...";

// Register the shader
api.registerShader(myShaderId, source);

// Dispatch the shader (must be called on the Render Thread)
api.dispatchShader(myShaderId, groupsX, groupsY, groupsZ);
```

## Runtime Requirement
This API is a "thin" interface. For the GPU functionality to work at runtime, the main **GPU Load** mod must be installed in the user's `mods/` folder.

## License
MIT License (see the LICENSE.txt file for details)

---

# GPU Load API (日本語)

このプロジェクトは「GPU Load」Modの公式APIです。他のMod開発者がCompute Shaderを使用して、重い計算処理をGPUに簡単にオフロードできるように設計されています。

## 概要
GPU Load APIは、以下の機能への標準化されたインターフェースを提供します。
* GPUの互換性と機能サポートの確認。
* カスタムCompute Shaderのコンパイルと登録。
* GPU上でのシェーダーの実行（ディスパッチ）。
* GPUハードウェア情報の取得。

## 開発者ガイド

### 1. 依存関係の追加
あなたのMod開発でこのAPIを使用するには、`gpu-load-API` のJARファイルをプロジェクトの依存関係に追加してください。

### 2. APIへのアクセス
`GPULoaderAPI` エントリポイントを通じてAPI機能にアクセスできます。

```java
IGPUComputeAPI api = GPULoaderAPI.getInstance();

if (GPULoaderAPI.isAvailable()) {
    // GPU Load本体が導入されており、APIが利用可能です。
    if (api.isSupported()) {
        // ハードウェアがCompute Shaderをサポートしています。
    }
}
```

### 3. シェーダーの登録と使用
```java
ResourceLocation myShaderId = new ResourceLocation("yourmod", "my_compute_shader");
String source = "... GLSLソースコード ...";

// シェーダーを登録
api.registerShader(myShaderId, source);

// シェーダーを実行 (レンダースレッドで呼び出す必要があります)
api.dispatchShader(myShaderId, groupsX, groupsY, groupsZ);
```

## 実行時の要件
このAPIはインターフェースのみを提供します。実行時に実際にGPU機能を利用するには、メインの **GPU Load** Modが `mods/` フォルダにインストールされている必要があります。

## ライセンス
MIT License (詳細は LICENSE.txt を参照してください)
