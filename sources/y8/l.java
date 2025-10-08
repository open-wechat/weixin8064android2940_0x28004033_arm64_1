package y8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c8.s;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class l extends c8.a implements Handler.Callback {
    public int A;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f432814o;

    /* renamed from: p, reason: collision with root package name */
    public final k f432815p;

    /* renamed from: q, reason: collision with root package name */
    public final h f432816q;

    /* renamed from: r, reason: collision with root package name */
    public final s f432817r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f432818s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f432819t;

    /* renamed from: u, reason: collision with root package name */
    public int f432820u;

    /* renamed from: v, reason: collision with root package name */
    public Format f432821v;

    /* renamed from: w, reason: collision with root package name */
    public e f432822w;

    /* renamed from: x, reason: collision with root package name */
    public i f432823x;

    /* renamed from: y, reason: collision with root package name */
    public j f432824y;

    /* renamed from: z, reason: collision with root package name */
    public j f432825z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k kVar, Looper looper) {
        super(3);
        h hVar = h.f432810a;
        kVar.getClass();
        this.f432815p = kVar;
        this.f432814o = looper == null ? null : new Handler(looper, this);
        this.f432816q = hVar;
        this.f432817r = new s();
    }

    @Override // c8.c0
    public int c(Format format) {
        ((g) this.f432816q).getClass();
        String str = format.f25709i;
        if ("text/vtt".equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 4;
        }
        return MimeTypes.BASE_TYPE_TEXT.equals(j9.k.b(format.f25709i)) ? 1 : 0;
    }

    @Override // c8.b0
    public boolean h() {
        return this.f432819t;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f432815p.a((List) message.obj);
        return true;
    }

    @Override // c8.b0
    public void i(long j16, long j17) throws c8.e {
        boolean z16;
        s sVar = this.f432817r;
        if (this.f432819t) {
            return;
        }
        if (this.f432825z == null) {
            this.f432822w.b(j16);
            try {
                this.f432825z = (j) this.f432822w.dequeueOutputBuffer();
            } catch (f e16) {
                throw c8.e.a(e16, this.f20480f);
            }
        }
        if (this.f20481g != 2) {
            return;
        }
        if (this.f432824y != null) {
            long jW = w();
            z16 = false;
            while (jW <= j16) {
                this.A++;
                jW = w();
                z16 = true;
            }
        } else {
            z16 = false;
        }
        j jVar = this.f432825z;
        if (jVar != null) {
            if (jVar.b(4)) {
                if (!z16 && w() == Database.DictDefaultMatchValue) {
                    if (this.f432820u == 2) {
                        x();
                        this.f432822w.release();
                        this.f432822w = null;
                        this.f432820u = 0;
                        this.f432822w = ((g) this.f432816q).a(this.f432821v);
                    } else {
                        x();
                        this.f432819t = true;
                    }
                }
            } else if (this.f432825z.f219620e <= j16) {
                j jVar2 = this.f432824y;
                if (jVar2 != null) {
                    jVar2.l();
                }
                j jVar3 = this.f432825z;
                this.f432824y = jVar3;
                this.f432825z = null;
                this.A = jVar3.i(j16);
                z16 = true;
            }
        }
        if (z16) {
            List listJ = this.f432824y.j(j16);
            Handler handler = this.f432814o;
            if (handler != null) {
                handler.obtainMessage(0, listJ).sendToTarget();
            } else {
                this.f432815p.a(listJ);
            }
        }
        if (this.f432820u == 2) {
            return;
        }
        while (!this.f432818s) {
            try {
                if (this.f432823x == null) {
                    i iVar = (i) this.f432822w.a();
                    this.f432823x = iVar;
                    if (iVar == null) {
                        return;
                    }
                }
                if (this.f432820u == 1) {
                    i iVar2 = this.f432823x;
                    iVar2.f219601d = 4;
                    this.f432822w.c(iVar2);
                    this.f432823x = null;
                    this.f432820u = 2;
                    return;
                }
                int iV = v(sVar, this.f432823x, false);
                if (iV == -4) {
                    if (this.f432823x.b(4)) {
                        this.f432818s = true;
                    } else {
                        i iVar3 = this.f432823x;
                        iVar3.f432811i = sVar.f20607a.C;
                        iVar3.f219617f.flip();
                    }
                    this.f432822w.c(this.f432823x);
                    this.f432823x = null;
                } else if (iV == -3) {
                    return;
                }
            } catch (f e17) {
                throw c8.e.a(e17, this.f20480f);
            }
        }
    }

    @Override // c8.b0
    public boolean isReady() {
        return true;
    }

    @Override // c8.a
    public void m() {
        this.f432821v = null;
        List listEmptyList = Collections.emptyList();
        Handler handler = this.f432814o;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f432815p.a(listEmptyList);
        }
        x();
        this.f432822w.release();
        this.f432822w = null;
        this.f432820u = 0;
    }

    @Override // c8.a
    public void p(long j16, boolean z16) {
        List listEmptyList = Collections.emptyList();
        Handler handler = this.f432814o;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f432815p.a(listEmptyList);
        }
        this.f432818s = false;
        this.f432819t = false;
        if (this.f432820u == 0) {
            x();
            this.f432822w.flush();
            return;
        }
        x();
        this.f432822w.release();
        this.f432822w = null;
        this.f432820u = 0;
        this.f432822w = ((g) this.f432816q).a(this.f432821v);
    }

    @Override // c8.a
    public void u(Format[] formatArr, long j16) {
        Format format = formatArr[0];
        this.f432821v = format;
        if (this.f432822w != null) {
            this.f432820u = 1;
        } else {
            this.f432822w = ((g) this.f432816q).a(format);
        }
    }

    public final long w() {
        int i16 = this.A;
        return (i16 == -1 || i16 >= this.f432824y.h()) ? Database.DictDefaultMatchValue : this.f432824y.a(this.A);
    }

    public final void x() {
        this.f432823x = null;
        this.A = -1;
        j jVar = this.f432824y;
        if (jVar != null) {
            jVar.l();
            this.f432824y = null;
        }
        j jVar2 = this.f432825z;
        if (jVar2 != null) {
            jVar2.l();
            this.f432825z = null;
        }
    }
}
