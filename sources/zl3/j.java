package zl3;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.n0;
import c75.s0;
import c75.y;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import o55.r;

/* loaded from: classes9.dex */
public final class j implements y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f446176d;

    public j(m mVar) {
        this.f446176d = mVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        List data;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        int iX = i16 - ((n0) adapter).X();
        if (iX >= 0) {
            m mVar = this.f446176d;
            WxRecyclerAdapter wxRecyclerAdapter2 = mVar.f446184g;
            if (iX < ((wxRecyclerAdapter2 == null || (data = wxRecyclerAdapter2.getData()) == null) ? 0 : data.size())) {
                List data2 = wxRecyclerAdapter.getData();
                Activity context = mVar.getContext();
                i iVar = new i(mVar, i16);
                kotlin.jvm.internal.o.g(context, "context");
                r rVar = new r(context, view);
                rVar.f316747u = new im3.b(context);
                rVar.f316750x = new im3.c(iVar);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int width = iArr[0] + (view.getWidth() / 2);
                int i17 = iArr[1];
                int height = view.getHeight() + i17;
                int i18 = i17 >= 0 ? i17 : 0;
                if (height > a3.f181960a.getResources().getDisplayMetrics().heightPixels) {
                    height = a3.f181960a.getResources().getDisplayMetrics().heightPixels;
                }
                Point point = new Point(width, (i18 + height) / 2);
                rVar.n(point.x, point.y);
                m2.j(d05.o.TAG, "onLongClick " + iX + " id:" + ((vl3.g) data2.get(iX)).f384325d.toJSON(), null);
            }
        }
        return true;
    }
}
