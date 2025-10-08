package zu1;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f447480a;

    /* renamed from: b, reason: collision with root package name */
    public final q3 f447481b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.gif.a f447482c;

    /* renamed from: d, reason: collision with root package name */
    public long f447483d;

    public f(String outputPath, int i16, int i17, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        this.f447480a = "MicroMsg.EmojiMixGifEncoder";
        q3 q3Var = new q3("EmojiMixer_gifEncode");
        this.f447481b = q3Var;
        this.f447482c = z16 ? new com.tencent.mm.plugin.gif.p(outputPath, i16, i17, j16) : new com.tencent.mm.plugin.gif.w(outputPath, i16, i17, j16, 20);
        q3Var.post(new c(this, z16));
    }
}
