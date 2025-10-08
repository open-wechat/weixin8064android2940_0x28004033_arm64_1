package zu;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import ru0.p;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f447439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f447439d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
            p.d().k(this.f447439d);
        } catch (Exception e16) {
            m2.e("FlutterBSGetPoiHelper", "stop locationGeo failed: " + e16.getMessage(), null);
        }
        return f0.f319900a;
    }
}
