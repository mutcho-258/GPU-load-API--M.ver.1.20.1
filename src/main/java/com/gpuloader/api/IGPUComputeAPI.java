package com.gpuloader.api;

import net.minecraft.resources.ResourceLocation;

/**
 * GPUアクセラレーション機能を利用するためのメインAPIインターフェース。
 */
public interface IGPUComputeAPI {
    /**
     * カスタムタスクを送信し、レンダースレッド上で実行します。
     */
    <T> void submitTask(IGPUTask<T> task);

    /**
     * Compute Shaderがサポートされている環境か確認します。
     */
    boolean isSupported();

    /**
     * GPU固有の最適なワークグループサイズ（LOCAL_SIZE）を取得します。
     */
    int getOptimalWorkgroupSize();

    /**
     * Compute Shaderをコンパイルして登録します。
     * @param id シェーダーの識別子
     * @param source シェーダーのソースコード
     * @return 登録に成功した場合はtrue
     */
    boolean registerShader(ResourceLocation id, String source);

    /**
     * Compute Shaderをコンパイルオプション付きでコンパイルして登録します。
     * #defineマクロの注入やLOCAL_SIZEの自動注入などが可能です。
     *
     * <p>使用例:</p>
     * <pre>{@code
     * ShaderCompileOptions opts = ShaderCompileOptions.builder()
     *     .define("MAX_ENTITIES", 512)
     *     .injectLocalSize(true)
     *     .build();
     * api.registerShader(myId, source, opts);
     * }</pre>
     *
     * @param id シェーダーの識別子
     * @param source シェーダーのソースコード
     * @param options コンパイルオプション
     * @return 登録に成功した場合はtrue
     */
    default boolean registerShader(ResourceLocation id, String source, ShaderCompileOptions options) {
        // デフォルト実装: オプションを無視して従来のメソッドに委譲（後方互換性のため）
        return registerShader(id, source);
    }

    /**
     * 登録済みのCompute Shaderを実行（ディスパッチ）します。
     * このメソッドはレンダースレッド内（タスク内など）で呼び出す必要があります。
     */
    void dispatchShader(ResourceLocation id, int x, int y, int z);

    /**
     * 指定したIDのプログラムを使用状態にします。
     */
    void useShader(ResourceLocation id);

    /**
     * 登録済みシェーダーのOpenGLプログラムIDを取得します。
     * Uniform変数の設定等に使用できます。
     * @param id シェーダーの識別子
     * @return OpenGLプログラムID。未登録の場合は-1
     */
    int getShaderProgramId(ResourceLocation id);

    /**
     * GPU（グラフィックカード）のレンダラー名を取得します。（例: "NVIDIA GeForce RTX 3080"）
     * @return レンダラー名
     */
    String getGpuRenderer();

    /**
     * GPU（グラフィックカード）のベンダー名を取得します。（例: "NVIDIA Corporation"）
     * @return ベンダー名
     */
    String getGpuVendor();

    /**
     * 内蔵GPU（Intel HD等）かどうかを判定します。
     * @return 内蔵GPUの場合true
     */
    boolean isIntegratedGPU();

    /**
     * 指定したサイズの Persistent Mapped Buffer を作成します。
     * 内部で Upload 用と Readback 用のバッファがダブルバッファリングとして構築されます。
     *
     * @param inputCapacity バイト単位の入力（CPU→GPU）バッファサイズ
     * @param outputCapacity バイト単位の出力（GPU→CPU）バッファサイズ
     * @return 初期化前の {@link IPersistentBuffer} インスタンス。利用前に {@link IPersistentBuffer#init()} を呼ぶ必要があります。
     */
    default IPersistentBuffer createPersistentBuffer(int inputCapacity, int outputCapacity) {
        throw new UnsupportedOperationException("Persistent Buffer is not supported in this API implementation.");
    }
}
