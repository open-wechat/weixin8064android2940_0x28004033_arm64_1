package yv2;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import rd5.t0;

/* loaded from: classes6.dex */
public class p implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f440032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f440033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f440034f;

    public p(u uVar, String str, int i16) {
        this.f440034f = uVar;
        this.f440032d = str;
        this.f440033e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        oh5.l lVar = new oh5.l(Boolean.valueOf(((IPCBoolean) obj).f64400d), this.f440032d);
        u uVar = this.f440034f;
        int i16 = this.f440033e;
        uVar.getClass();
        ((t0) t0.f344539d).B(new o(uVar, lVar, i16));
    }
}
