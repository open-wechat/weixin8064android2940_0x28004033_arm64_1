package yx4;

import android.app.Activity;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import dl.ct;
import kotlin.jvm.internal.o;
import yx4.v;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public int f440325a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f440326b;

    /* renamed from: c, reason: collision with root package name */
    public i8 f440327c;

    /* renamed from: d, reason: collision with root package name */
    public String f440328d = "";

    /* renamed from: e, reason: collision with root package name */
    public e0 f440329e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f440330f;

    public w() {
        final b0 b0Var = b0.f50648d;
        this.f440330f = new IListener<ScanTranslationResultEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.gallery.query.ScanTransImage$scanTranslationResultEventListener$1
            {
                this.__eventId = -1699517927;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanTranslationResultEvent event = (ScanTranslationResultEvent) iEvent;
                o.g(event, "event");
                ct ctVar = event.f52085g;
                m2.j("MicroMsg.ScanTransImageUtil", "scanTranslationResult %d, %s", Integer.valueOf(ctVar.f212513a), Boolean.valueOf(ctVar.f212515c));
                x3.h(new v(this.f189287d, event));
                return true;
            }
        };
    }
}
