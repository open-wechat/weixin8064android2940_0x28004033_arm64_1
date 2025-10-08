package ys1;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class z extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f439208d;

    /* renamed from: e, reason: collision with root package name */
    public final int f439209e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f439210f;

    public z(Resources resources) {
        this.f439208d = new ColorDrawable(resources.getColor(R.color.f35729k6));
        this.f439209e = resources.getDimensionPixelSize(R.dimen.a36);
        this.f439210f = new ColorDrawable(resources.getColor(R.color.aaw));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        rect.set(0, 0, 0, this.f439209e);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    @Override // androidx.recyclerview.widget.m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.graphics.Canvas r13, androidx.recyclerview.widget.RecyclerView r14, androidx.recyclerview.widget.e3 r15) {
        /*
            r12 = this;
            int r15 = r14.getPaddingLeft()
            int r0 = r14.getWidth()
            int r1 = r14.getPaddingRight()
            int r0 = r0 - r1
            int r1 = r14.getChildCount()
            r2 = 0
            r3 = r2
        L13:
            if (r3 >= r1) goto La6
            android.view.View r4 = r14.getChildAt(r3)
            r5 = r4
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r5 = r5.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r6 = r4.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$LayoutParams r6 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r6
            int r7 = r4.getBottom()
            int r6 = r6.bottomMargin
            int r7 = r7 + r6
            int r6 = r12.f439209e
            int r6 = r6 + r7
            int r4 = r4.getVisibility()
            r8 = 8
            android.graphics.drawable.Drawable r9 = r12.f439210f
            if (r4 == r8) goto L98
            int r4 = r5.getVisibility()
            if (r4 != r8) goto L41
            goto L98
        L41:
            boolean r4 = r5 instanceof com.tencent.mm.plugin.downloader_app.ui.TaskManagerHeaderView
            android.graphics.drawable.Drawable r10 = r12.f439208d
            if (r4 != 0) goto L91
            boolean r4 = r5 instanceof com.tencent.mm.plugin.downloader_app.ui.TaskHeaderView
            if (r4 != 0) goto L91
            boolean r4 = r5 instanceof com.tencent.mm.plugin.downloader_app.ui.ExpandView
            if (r4 == 0) goto L50
            goto L91
        L50:
            boolean r4 = r5 instanceof com.tencent.mm.plugin.downloader_app.ui.TaskItemView
            if (r4 == 0) goto La2
            int r4 = r3 + 1
            android.view.View r4 = r14.getChildAt(r4)
            if (r4 == 0) goto L78
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r4 = r4.getChildAt(r2)
            boolean r11 = r4 instanceof com.tencent.mm.plugin.downloader_app.ui.TaskHeaderView
            if (r11 == 0) goto L67
            goto La2
        L67:
            boolean r11 = r4 instanceof com.tencent.mm.plugin.downloader_app.ui.ExpandView
            if (r11 == 0) goto L78
            int r4 = r4.getVisibility()
            if (r4 != r8) goto L78
            r10.setBounds(r15, r7, r0, r6)
            r10.draw(r13)
            goto La2
        L78:
            com.tencent.mm.plugin.downloader_app.ui.TaskItemView r5 = (com.tencent.mm.plugin.downloader_app.ui.TaskItemView) r5
            int r4 = r5.getNamePaddingLeft()
            int r4 = r4 + r15
            r10.setBounds(r4, r7, r0, r6)
            r10.draw(r13)
            int r4 = r5.getNamePaddingLeft()
            int r4 = r4 + r15
            r9.setBounds(r15, r7, r4, r6)
            r9.draw(r13)
            goto La2
        L91:
            r10.setBounds(r15, r7, r0, r6)
            r10.draw(r13)
            goto La2
        L98:
            boolean r4 = r5 instanceof com.tencent.mm.plugin.downloader_app.ui.TaskItemView
            if (r4 == 0) goto La2
            r9.setBounds(r15, r7, r0, r6)
            r9.draw(r13)
        La2:
            int r3 = r3 + 1
            goto L13
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ys1.z.f(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.e3):void");
    }
}
