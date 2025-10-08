package ya2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.na4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class a implements ab2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f433389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f433390b;

    public a(b bVar, Context context) {
        this.f433389a = bVar;
        this.f433390b = context;
    }

    @Override // ab2.a
    public void a() throws Resources.NotFoundException {
        b bVar = this.f433389a;
        View view = bVar.f433396p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = bVar.f433395o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = bVar.f433393m;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string = this.f433390b.getResources().getString(R.string.hky);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        bVar.f111735g.d(string);
    }

    @Override // ab2.a
    public boolean b() {
        return this.f433389a.o();
    }

    @Override // ab2.a
    public void c(boolean z16, int i16, na4 na4Var) throws Resources.NotFoundException {
        b bVar = this.f433389a;
        View view = bVar.f433395o;
        int i17 = i16 > 0 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = bVar.f433396p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorInviteVisitorPanel$inviteWidget$1", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            String string = this.f433390b.getResources().getString(R.string.lz9, Integer.valueOf(i16));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            na4 na4Var2 = na4Var == null ? ((d4) bVar.f433391h.a(d4.class)).T : na4Var;
            Resources resources = bVar.f111732d.getResources();
            kotlin.jvm.internal.o.g(na4Var2, "<this>");
            String string2 = resources.getString(R.string.fvz, p92.f.a(na4Var2.f405535d));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            bVar.v(string, string2);
        }
    }
}
