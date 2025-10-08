package yl4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import pl4.c;
import tl4.d;
import tl4.n0;
import zl4.a0;
import zl4.e;
import zl4.f0;
import zl4.g;
import zl4.g0;
import zl4.h;
import zl4.h0;
import zl4.i;
import zl4.j;
import zl4.k;
import zl4.k0;
import zl4.l;
import zl4.t;

/* loaded from: classes13.dex */
public class b extends c2 {

    /* renamed from: d */
    public final n0 f437734d;

    /* renamed from: e */
    public final d f437735e;

    /* renamed from: f */
    public final bm4.d f437736f;

    /* renamed from: h */
    public boolean f437738h = false;

    /* renamed from: g */
    public final k f437737g = new k();

    public b(n0 n0Var, d dVar, bm4.d dVar2) {
        this.f437734d = n0Var;
        this.f437735e = dVar;
        this.f437736f = dVar2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        boolean z16 = this.f437738h;
        d dVar = this.f437735e;
        return z16 ? dVar.D() + 1 : dVar.D();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        d dVar = this.f437735e;
        c cVarL = dVar.l(i16);
        if (cVarL != null) {
            return cVarL.c();
        }
        if (this.f437738h && i16 == dVar.D()) {
            return 30;
        }
        m2.e("MicroMsg.Note.NoteRecyclerViewAdapter", "getItemViewType, item is null, position is %d", Integer.valueOf(i16));
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        zl4.a aVar = (zl4.a) h3Var;
        synchronized (this) {
            c cVarL = this.f437735e.l(i16);
            if (cVarL == null || cVarL.c() != aVar.h()) {
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(cVarL == null);
                objArr[1] = Integer.valueOf(i16);
                m2.e("MicroMsg.Note.NoteRecyclerViewAdapter", "onBindViewHolder, item is null %b, position is %d", objArr);
            } else {
                aVar.i(cVarL, i16, cVarL.c());
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        m2.j("MicroMsg.Note.NoteRecyclerViewAdapter", "onCreateViewHolder viewType = " + i16, null);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(((Integer) this.f437737g.f446216a.get(i16)).intValue(), viewGroup, false);
        n0 n0Var = this.f437734d;
        d dVar = this.f437735e;
        bm4.d dVar2 = this.f437736f;
        if (i16 == 20) {
            return new e(viewInflate, n0Var, dVar, dVar2);
        }
        if (i16 == 30) {
            return new g(viewInflate, n0Var, dVar);
        }
        switch (i16) {
            case -3:
                return new i(viewInflate, n0Var, dVar);
            case -2:
                return new zl4.b(viewInflate, n0Var, dVar);
            case -1:
                return new a0(viewInflate, n0Var, dVar);
            case 0:
                return new g0(viewInflate, n0Var, dVar);
            case 1:
                return new f0(viewInflate, n0Var, dVar);
            case 2:
                return new j(viewInflate, n0Var, dVar);
            case 3:
                return new l(viewInflate, n0Var, dVar);
            case 4:
                return new k0(viewInflate, n0Var, dVar, dVar2);
            case 5:
                return new h(viewInflate, n0Var, dVar);
            case 6:
                return new h0(viewInflate, n0Var, dVar);
            case 7:
                return new t(viewInflate, n0Var, dVar);
            default:
                return null;
        }
    }
}
