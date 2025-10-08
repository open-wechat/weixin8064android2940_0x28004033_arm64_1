package y94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;

/* loaded from: classes2.dex */
public class t0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433331d;

    public t0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433331d = topStoryFSVideoUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r21, android.view.MotionEvent r22) {
        /*
            r20 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$6"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r21
            r4.add(r5)
            r6 = r22
            r4.add(r6)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r20
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r0 = r20
            com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI r1 = r0.f433331d
            android.view.View r2 = r1.f165180v
            int r2 = r2.getVisibility()
            r3 = 0
            if (r2 != 0) goto Lcd
            float r2 = r22.getX()
            float r4 = r22.getY()
            android.view.View r5 = r1.f165182x
            r1.getClass()
            if (r5 != 0) goto L40
            goto L6a
        L40:
            r6 = 2
            int[] r6 = new int[r6]
            r5.getLocationOnScreen(r6)
            r7 = r6[r3]
            r8 = 1
            r6 = r6[r8]
            int r9 = r5.getMeasuredWidth()
            int r9 = r9 + r7
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r6
            float r6 = (float) r6
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L6a
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L6a
            float r4 = (float) r7
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L6a
            float r4 = (float) r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L6a
            goto L6b
        L6a:
            r8 = r3
        L6b:
            if (r8 == 0) goto L85
            r1 = 0
            java.lang.String r2 = "MicroMsg.TopStory.TopStoryFSVideoUI"
            java.lang.String r4 = "touch in mContentViewNotFull"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
            java.lang.String r8 = "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$6"
            java.lang.String r9 = "android/view/View$OnTouchListener"
            java.lang.String r10 = "onTouch"
            java.lang.String r11 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r6 = 0
            r7 = r20
            ie0.a.i(r6, r7, r8, r9, r10, r11)
            return r3
        L85:
            android.view.View r1 = r1.f165180v
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.add(r4)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r13 = r2.toArray()
            java.lang.String r14 = "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$6"
            java.lang.String r15 = "onTouch"
            java.lang.String r16 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.lang.String r17 = "android/view/View_EXEC_"
            java.lang.String r18 = "setVisibility"
            java.lang.String r19 = "(I)V"
            r12 = r1
            ie0.a.d(r12, r13, r14, r15, r16, r17, r18, r19)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r13 = "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$6"
            java.lang.String r14 = "onTouch"
            java.lang.String r15 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.lang.String r16 = "android/view/View_EXEC_"
            java.lang.String r17 = "setVisibility"
            java.lang.String r18 = "(I)V"
            r12 = r1
            ie0.a.f(r12, r13, r14, r15, r16, r17, r18)
        Lcd:
            java.lang.String r8 = "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$6"
            java.lang.String r9 = "android/view/View$OnTouchListener"
            java.lang.String r10 = "onTouch"
            java.lang.String r11 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r6 = 0
            r7 = r20
            ie0.a.i(r6, r7, r8, r9, r10, r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y94.t0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
