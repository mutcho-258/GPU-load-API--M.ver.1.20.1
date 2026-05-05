package com.gpuloader.api;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/**
 * GPU-load APIへのエントリポイント。
 *
 * <p>{@link #getInstance()} は常に非nullのインスタンスを返します。
 * GPU-load本体が未導入の場合は、何もしないNoOp実装が返されます。
 * GPU機能が実際に利用可能かどうかは {@link #isAvailable()} で確認できます。</p>
 *
 * <p>使用例:</p>
 * <pre>{@code
 * IGPUComputeAPI api = GPULoaderAPI.getInstance();
 * if (GPULoaderAPI.isAvailable()) {
 *     // GPU-loadが導入されている環境
 *     api.registerShader(myId, source);
 * }
 * // もしくは isSupported() で安全に分岐
 * if (api.isSupported()) {
 *     api.dispatchShader(myId, groups, 1, 1);
 * }
 * }</pre>
 */
public class GPULoaderAPI {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static IGPUComputeAPI instance = NoOpGPUComputeAPI.INSTANCE;

    /**
     * APIインスタンスを取得します。
     * GPU-load本体が未導入の場合でも、常に非nullのインスタンスを返します。
     * （NoOp実装が返され、すべての操作は安全に無視されます）
     */
    public static IGPUComputeAPI getInstance() {
        return instance;
    }

    /**
     * GPU-load本体が導入され、API実装が登録されているかどうかを確認します。
     * @return GPU-load本体が利用可能な場合true
     */
    public static boolean isAvailable() {
        return !(instance instanceof NoOpGPUComputeAPI);
    }

    /**
     * APIの実装を登録します。内部利用向け。
     */
    public static void registerInternal(IGPUComputeAPI apiImplementation) {
        if (isAvailable()) {
            LOGGER.warn("GPU-load API implementation is already registered. Overwriting.");
        }
        instance = apiImplementation;
        LOGGER.info("GPU-load API implementation registered successfully.");
    }
}

