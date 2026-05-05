package com.gpuloader.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * シェーダーコンパイル時のオプションを保持するクラス。
 * #define マクロの注入やLOCAL_SIZEの自動注入設定などを管理します。
 *
 * <p>使用例:</p>
 * <pre>{@code
 * ShaderCompileOptions opts = ShaderCompileOptions.builder()
 *     .define("MAX_ENTITIES", 1024)
 *     .define("ENABLE_BIOME", 1)
 *     .injectLocalSize(true)
 *     .build();
 *
 * api.registerShader(myId, shaderSource, opts);
 * }</pre>
 */
public class ShaderCompileOptions {

    private final Map<String, String> defines;
    private final boolean injectLocalSize;

    private ShaderCompileOptions(Map<String, String> defines, boolean injectLocalSize) {
        this.defines = Collections.unmodifiableMap(defines);
        this.injectLocalSize = injectLocalSize;
    }

    /**
     * 定義されたマクロのマップを取得します。
     * @return #define名 → 値 のMap（不変）
     */
    public Map<String, String> getDefines() {
        return defines;
    }

    /**
     * GPU固有の最適なLOCAL_SIZEを自動的に#defineとして注入するかどうか。
     * @return 自動注入する場合true
     */
    public boolean shouldInjectLocalSize() {
        return injectLocalSize;
    }

    /**
     * デフォルトのオプション（マクロなし、LOCAL_SIZE注入なし）を返します。
     */
    public static ShaderCompileOptions defaults() {
        return new ShaderCompileOptions(Collections.emptyMap(), false);
    }

    /**
     * ビルダーを作成します。
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Map<String, String> defines = new LinkedHashMap<>();
        private boolean injectLocalSize = false;

        private Builder() {}

        /**
         * #define マクロを追加します。
         * @param name マクロ名
         * @param value 値（int）
         * @return this
         */
        public Builder define(String name, int value) {
            defines.put(name, String.valueOf(value));
            return this;
        }

        /**
         * #define マクロを追加します。
         * @param name マクロ名
         * @param value 値（float）
         * @return this
         */
        public Builder define(String name, float value) {
            defines.put(name, String.valueOf(value));
            return this;
        }

        /**
         * #define マクロを追加します。（値なしフラグ）
         * @param name マクロ名
         * @return this
         */
        public Builder define(String name) {
            defines.put(name, null);
            return this;
        }

        /**
         * GPU固有の最適なLOCAL_SIZEを自動的に #define LOCAL_SIZE として注入します。
         * @param inject 注入するならtrue
         * @return this
         */
        public Builder injectLocalSize(boolean inject) {
            this.injectLocalSize = inject;
            return this;
        }

        /**
         * オプションを構築します。
         */
        public ShaderCompileOptions build() {
            return new ShaderCompileOptions(new LinkedHashMap<>(defines), injectLocalSize);
        }
    }
}
