package z91;

import com.tencent.mm.plugin.appbrand.media.record.a0;
import com.tencent.mm.plugin.appbrand.media.record.m0;
import com.tencent.mm.plugin.appbrand.media.record.r;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import wk.v;
import wk.w;

/* loaded from: classes15.dex */
public class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f442885a;

    public a(c cVar) {
        this.f442885a = cVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.Record.AppBrandRecorder", "state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        b bVar = this.f442885a.f442891f;
        if (bVar != null) {
            r rVar = (r) bVar;
            rVar.getClass();
            m2.j("MicroMsg.Record.AudioRecordMgr", "onRecError state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            rVar.f80890a.h(1);
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        a0 a0Var;
        y91.e eVar;
        c cVar;
        m2.j("MicroMsg.Record.AppBrandRecorder", "onRecPcmDataReady()", null);
        b bVar = this.f442885a.f442891f;
        if (bVar == null || (eVar = (a0Var = ((r) bVar).f80890a).f80848f) == null || (cVar = a0Var.f80843a) == null) {
            return;
        }
        w wVar = cVar.f442886a;
        a0Var.f80851i += wVar != null ? wVar.f392680h : 20;
        try {
            if (eVar.a(a0Var.f80850h, bArr, i16)) {
                return;
            }
            m2.e("MicroMsg.Record.AudioRecordMgr", "encode pcm fail!", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AudioRecordMgr", e16, "onRecPcmDataReady", new Object[0]);
            RecordParam recordParam = a0Var.f80846d;
            if (recordParam != null && "mp3".equalsIgnoreCase(recordParam.f80895h)) {
                m0.a(19);
                return;
            }
            RecordParam recordParam2 = a0Var.f80846d;
            if (recordParam2 == null || !"aac".equalsIgnoreCase(recordParam2.f80895h)) {
                return;
            }
            m0.a(23);
        }
    }
}
