package y94;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class n0 implements aa4.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f433318a;

    public n0(o0 o0Var) {
        this.f433318a = o0Var;
    }

    @Override // aa4.a0
    public void a() {
        View view = this.f433318a.f433321b.f165180v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$18$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$18$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // aa4.a0
    public void onDismiss() {
        o0 o0Var = this.f433318a;
        o0Var.f433321b.f165165J.k();
        View decorView = o0Var.f433321b.getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 2 | 4096 | 4);
    }
}
