package zl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ringtone.uic.z1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.m0;
import yq4.e0;
import yq4.f0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f446174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f446175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, int i16) {
        super(0);
        this.f446174d = mVar;
        this.f446175e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        List data;
        e0 e0Var;
        yq4.f fVar;
        List data2;
        List data3;
        m mVar = this.f446174d;
        WxRecyclerAdapter wxRecyclerAdapter = mVar.f446184g;
        if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
            int i16 = this.f446175e;
            vl3.f fVar2 = (vl3.f) data.get(i16);
            if (fVar2 != null) {
                AppCompatActivity activity = mVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                z zVar = z.f207384a;
                q qVar = (q) zVar.a(activity).a(q.class);
                qVar.getClass();
                AppCompatActivity activity2 = qVar.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                ((z1) zVar.a(activity2).a(z1.class)).B3();
                AppCompatActivity activity3 = qVar.getActivity();
                kotlin.jvm.internal.o.g(activity3, "activity");
                m mVar2 = (m) zVar.a(activity3).a(m.class);
                WxRecyclerAdapter wxRecyclerAdapter2 = mVar2.f446184g;
                vl3.f fVar3 = (wxRecyclerAdapter2 == null || (data3 = wxRecyclerAdapter2.getData()) == null) ? null : (vl3.f) data3.get(i16);
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.plugin.ringtone.data.RingtoneConvertData");
                vl3.g gVar = (vl3.g) fVar3;
                WxRecyclerAdapter wxRecyclerAdapter3 = mVar2.f446184g;
                if (wxRecyclerAdapter3 != null && (data2 = wxRecyclerAdapter3.getData()) != null) {
                }
                WxRecyclerAdapter wxRecyclerAdapter4 = mVar2.f446184g;
                if (wxRecyclerAdapter4 != null) {
                    wxRecyclerAdapter4.notifyItemRemoved(i16);
                }
                yq4.g gVar2 = gVar.f384325d.f438786f;
                if (gVar2 != null && (fVar = gVar2.f438729d) != null) {
                    String strQ0 = x8.q0(fVar.f438718d);
                    kotlin.jvm.internal.o.d(strQ0);
                    dm3.a.a(3L, strQ0, 2L);
                }
                f0 f0Var = gVar.f384325d.f438785e;
                if (f0Var != null && (e0Var = f0Var.f438720d) != null) {
                    dm3.a.a(3L, String.valueOf(e0Var.f438716d), 1L);
                }
                AppCompatActivity activity4 = qVar.getActivity();
                kotlin.jvm.internal.o.g(activity4, "activity");
                b bVar = (b) zVar.a(activity4).a(b.class);
                bVar.getClass();
                cm3.i iVarI = cm3.l.E.i(((vl3.g) fVar2).f384325d);
                if (iVarI != null) {
                    bVar.f446165g.remove(iVarI.e());
                    m0.a(bVar.f446166h).remove(fVar2);
                }
                kotlinx.coroutines.l.d(qVar.getLifecycleScope(), null, null, new o(fVar2, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
