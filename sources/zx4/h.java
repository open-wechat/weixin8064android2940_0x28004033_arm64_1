package zx4;

import com.tencent.mm.autogen.mmdata.rpt.ImageFastEntryDetectStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import nt0.w1;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a */
    public ImageFastEntryDetectStruct f448069a;

    /* renamed from: b */
    public e f448070b;

    /* renamed from: c */
    public f f448071c;

    public final void a(int i16) {
        e eVar = this.f448070b;
        if (eVar != null) {
            eVar.f448044b = i16;
        }
        if (eVar != null) {
            eVar.f448048f = System.currentTimeMillis();
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        e eVar2 = this.f448070b;
        objArr[1] = eVar2 != null ? Long.valueOf(eVar2.f448048f) : null;
        m2.j("MicroMsg.ImageScanButtonReporter", "clickFinish clickResult: %d, %s", objArr);
        e eVar3 = this.f448070b;
        if (eVar3 != null && eVar3.f448050h) {
            return;
        }
        if (eVar3 != null) {
            eVar3.f448050h = true;
        }
        if (!(eVar3 != null && eVar3.f448044b == 1) && eVar3 != null) {
            eVar3.f448044b = 2;
        }
        if (eVar3 != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[9];
            objArr2[0] = eVar3.f448043a;
            objArr2[1] = Integer.valueOf(eVar3.f448044b);
            objArr2[2] = Integer.valueOf(eVar3.f448046d);
            objArr2[3] = Long.valueOf(eVar3.f448047e);
            objArr2[4] = Long.valueOf(eVar3.f448048f);
            ImageFastEntryDetectStruct imageFastEntryDetectStruct = this.f448069a;
            objArr2[5] = imageFastEntryDetectStruct != null ? imageFastEntryDetectStruct.f55632j : null;
            objArr2[6] = imageFastEntryDetectStruct != null ? imageFastEntryDetectStruct.f55633k : null;
            objArr2[7] = Integer.valueOf(eVar3.f448045c);
            objArr2[8] = Long.valueOf(eVar3.f448049g);
            g0Var.c(19778, objArr2);
        }
    }

    public final void b(int i16, int i17, long j16) {
        m2.j("MicroMsg.ImageScanButtonReporter", "clickScanButton entryType: " + i16 + ", iconType: %d, codeSessionId: " + j16, Integer.valueOf(i17));
        e eVar = new e();
        this.f448070b = eVar;
        eVar.f448043a = "";
        eVar.f448044b = 0;
        eVar.f448045c = 0;
        eVar.f448046d = 0;
        eVar.f448047e = 0L;
        eVar.f448048f = 0L;
        eVar.f448050h = false;
        ImageFastEntryDetectStruct imageFastEntryDetectStruct = this.f448069a;
        kotlin.jvm.internal.o.d(imageFastEntryDetectStruct);
        String str = imageFastEntryDetectStruct.f55628f;
        kotlin.jvm.internal.o.f(str, "getSessionId(...)");
        eVar.f448043a = str;
        eVar.f448045c = i16;
        eVar.f448046d = i17;
        eVar.f448047e = System.currentTimeMillis();
        if (i17 == 2) {
            eVar.f448049g = j16;
        } else {
            eVar.f448049g = 0L;
        }
    }

    public final void c(int i16, int i17) {
        HashMap map;
        f fVar = this.f448071c;
        boolean zB = false;
        if (fVar != null && fVar.f448055c == 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(',');
        sb6.append(i17);
        String string = sb6.toString();
        if (i16 == 1) {
            f fVar2 = this.f448071c;
            if (fVar2 != null && (map = fVar2.f448060h) != null) {
                zB = kotlin.jvm.internal.o.b(map.get(string), Boolean.TRUE);
            }
            if (zB) {
                return;
            }
        }
        f fVar3 = this.f448071c;
        if (fVar3 != null) {
            fVar3.f448060h.put(string, Boolean.TRUE);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar4 = this.f448071c;
        if (fVar4 == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).b(new g(fVar4, i16, i17, jCurrentTimeMillis), "ReportSearchButtonAction");
    }

    public final void d(int i16) {
        ImageFastEntryDetectStruct imageFastEntryDetectStruct = this.f448069a;
        if (imageFastEntryDetectStruct != null && imageFastEntryDetectStruct.f55631i == ((long) i16)) {
            if (!(imageFastEntryDetectStruct != null && imageFastEntryDetectStruct.f55629g == 0)) {
                return;
            }
        }
        ImageFastEntryDetectStruct imageFastEntryDetectStruct2 = this.f448069a;
        if (imageFastEntryDetectStruct2 != null) {
            imageFastEntryDetectStruct2.f55631i = i16;
        }
        if (imageFastEntryDetectStruct2 == null) {
            return;
        }
        imageFastEntryDetectStruct2.f55629g = System.currentTimeMillis();
    }

    public final void e(int i16, com.tencent.mm.modelimage.e0 e0Var) {
        ImageFastEntryDetectStruct imageFastEntryDetectStruct = new ImageFastEntryDetectStruct();
        this.f448069a = imageFastEntryDetectStruct;
        imageFastEntryDetectStruct.f55631i = 1L;
        imageFastEntryDetectStruct.f55630h = 1L;
        imageFastEntryDetectStruct.f55626d = System.currentTimeMillis();
        imageFastEntryDetectStruct.f55627e = i16;
        imageFastEntryDetectStruct.f55628f = imageFastEntryDetectStruct.b("SessionId", w1.s() + '_' + imageFastEntryDetectStruct.f55626d, true);
        imageFastEntryDetectStruct.f55632j = imageFastEntryDetectStruct.b("FileID", e0Var != null ? e0Var.f() : null, true);
        imageFastEntryDetectStruct.f55633k = imageFastEntryDetectStruct.b("AesKey", e0Var != null ? e0Var.d() : null, true);
        kotlin.jvm.internal.o.f(imageFastEntryDetectStruct.f55628f, "getSessionId(...)");
        f fVar = new f();
        System.currentTimeMillis();
        this.f448071c = fVar;
    }
}
