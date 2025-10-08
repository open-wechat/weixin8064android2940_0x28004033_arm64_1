package ya2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.na4;

/* loaded from: classes3.dex */
public final class u implements ab2.a {

    /* renamed from: a */
    public final /* synthetic */ y f433429a;

    public u(y yVar) {
        this.f433429a = yVar;
    }

    @Override // ab2.a
    public void a() {
        View view = this.f433429a.f433444u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel$inviteWidget$2", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel$inviteWidget$2", "notifyLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ab2.a
    public boolean b() {
        return this.f433429a.o();
    }

    @Override // ab2.a
    public void c(boolean z16, int i16, na4 na4Var) {
        View view = this.f433429a.f433444u;
        int i17 = i16 > 0 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel$inviteWidget$2", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel$inviteWidget$2", "notifyResponse", "(ZILcom/tencent/mm/protocal/protobuf/MicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
