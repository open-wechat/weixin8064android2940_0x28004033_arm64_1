package yu;

import com.tencent.mm.autogen.events.EcsTLMockRecCanvasCardEvent;
import dl.m4;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class m extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f439710d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        EcsTLMockRecCanvasCardEvent ecsTLMockRecCanvasCardEvent = new EcsTLMockRecCanvasCardEvent();
        String str = "ecs_tl_rec_card_" + System.currentTimeMillis();
        m4 m4Var = ecsTLMockRecCanvasCardEvent.f51446g;
        m4Var.f213571a = str;
        m4Var.f213572b = "{}";
        ecsTLMockRecCanvasCardEvent.e();
        return f0.f319900a;
    }
}
