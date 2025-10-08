package yb2;

import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import ki0.t;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.ma4;

/* loaded from: classes3.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f433608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(t tVar) {
        super(1);
        this.f433608d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ma4 it = (ma4) obj;
        o.g(it, "it");
        return Boolean.valueOf(x8.D0(this.f433608d.f289670d, it.getString(0)));
    }
}
