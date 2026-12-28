package ai.antigem.data.local

import java.io.IOException

/** Pinned mirror of the stable APT/Android 7 Termux bootstrap archives used by PRIYO CODEX. */
internal data class TermuxBootstrap(val tag: String, val arch: String, val size: Long, val digest: String) {
    val asset get() = "bootstrap-$arch.zip"
    val url get() = "$RELEASES/download/${tag.replace("+", "%2B")}/$asset"

    companion object {
        const val RELEASES = "https://github.com/FRAF39/FRAF1/releases"
        const val TAG = "bootstrap-2026.12.27-r1+apt.android-7"
        const val RELEASE_PAGE = "$RELEASES/tag/bootstrap-2026.12.27-r1%2Bapt.android-7"

        /** Exact sizes and SHA-256 digests of the assets in the pinned release. */
        private val pinned = mapOf(
            "aarch64" to (36_723_296L to "92cdf1e22687cf116b5d8faac6748c47afc3ebd29ec3d7e8c7502a107aa46554"),
            "arm" to (32_461_534L to "ff0d69ffd58ac7eed6ba57cbe2fe1a4bb3183aa2019c00a92b18503f625e030c"),
            "i686" to (35_298_428L to "d106c780bac158871b8512b0042fc4cf1f022cbc80479a586750fdbff050eaf3"),
            "x86_64" to (36_201_455L to "ac001acaf9d684b9d1a2af9b579968a4e71ce1de78a01d7dd604648f18dab199")
        )

        fun forArch(arch: String): TermuxBootstrap {
            val (size, digest) = pinned[arch] ?: throw IOException("Unsupported bootstrap architecture: $arch")
            return TermuxBootstrap(TAG, arch, size, digest)
        }
    }
}
