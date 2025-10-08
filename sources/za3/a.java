package za3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.HashMap;
import nt0.kc;

/* loaded from: classes2.dex */
public abstract class a extends n1 implements l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f443116h = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final int f443117d;

    /* renamed from: e, reason: collision with root package name */
    public final long f443118e;

    /* renamed from: f, reason: collision with root package name */
    public long f443119f;

    /* renamed from: g, reason: collision with root package name */
    public long f443120g;

    public a(int i16) {
        this.f443117d = i16;
        this.f443118e = kc.c();
        this.f443119f = kc.c();
        this.f443120g = kc.c();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int dispatch(com.tencent.mm.network.s sVar, v0 v0Var, l0 l0Var) {
        this.f443119f = kc.c();
        return super.dispatch(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f443120g = kc.c();
        f443116h.put(Integer.valueOf(getType()), new b(getType(), this.f443118e, this.f443119f, this.f443120g));
    }

    public /* synthetic */ a(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 0 : i16);
    }
}
