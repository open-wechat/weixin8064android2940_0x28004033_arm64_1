package yh;

import java.util.Map;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class w extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f436825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f436826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f436827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f436828g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f436829h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f436830i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f436831m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        super(1);
        this.f436825d = j16;
        this.f436826e = j17;
        this.f436827f = j18;
        this.f436828g = j19;
        this.f436829h = j26;
        this.f436830i = j27;
        this.f436831m = j28;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map myDict = (Map) obj;
        kotlin.jvm.internal.o.g(myDict, "myDict");
        float f16 = this.f436825d * 100.0f;
        float f17 = this.f436826e;
        myDict.put("top-ratio", Long.valueOf(fi5.d.c(f16 / f17)));
        myDict.put("fg-ratio", Long.valueOf(fi5.d.c((this.f436827f * 100.0f) / f17)));
        myDict.put("fgs-ratio", Long.valueOf(fi5.d.c((this.f436828g * 100.0f) / f17)));
        myDict.put("bg-ratio", Long.valueOf(fi5.d.c((this.f436829h * 100.0f) / f17)));
        myDict.put("sleep-ratio", Long.valueOf(fi5.d.c((this.f436830i * 100.0f) / f17)));
        myDict.put("cache-ratio", Long.valueOf(fi5.d.c((this.f436831m * 100.0f) / f17)));
        return oh5.f0.f319900a;
    }
}
