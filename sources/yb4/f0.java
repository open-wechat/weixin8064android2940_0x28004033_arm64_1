package yb4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class f0 implements kj3.f {

    /* renamed from: a, reason: collision with root package name */
    public float f433633a;

    /* renamed from: b, reason: collision with root package name */
    public float f433634b;

    /* renamed from: c, reason: collision with root package name */
    public final int f433635c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f433636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433637e;

    public f0(Context context, TimeEditorItemContainer timeEditorItemContainer) {
        this.f433637e = timeEditorItemContainer;
        this.f433635c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // kj3.f
    public void a(View itemView, MotionEvent event) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        TimeEditorItemContainer timeEditorItemContainer = this.f433637e;
        if (actionMasked == 0) {
            this.f433633a = event.getX();
            this.f433634b = event.getY();
            this.f433636d = false;
            timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
            timeEditorItemContainer.p(itemView, true);
            di5.l timeEditMenuChangeListener = timeEditorItemContainer.getTimeEditMenuChangeListener();
            if (timeEditMenuChangeListener != null) {
                timeEditMenuChangeListener.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float fAbs = Math.abs(event.getX() - this.f433633a);
                int i16 = this.f433635c;
                if (fAbs > i16 || Math.abs(event.getY() - this.f433634b) > i16) {
                    this.f433636d = true;
                    int i17 = TimeEditorItemContainer.f165895J;
                    timeEditorItemContainer.getClass();
                    timeEditorItemContainer.getTimeEditIcon().setVisibility(4);
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        if (timeEditorItemContainer.f165905v != null) {
            timeEditorItemContainer.post(new e0(timeEditorItemContainer));
            return;
        }
        if (timeEditorItemContainer.f165906w != null) {
            if (timeEditorItemContainer.getTimeEditIcon().getVisibility() == 0 && (timeEditorItemContainer.f165906w instanceof kj3.b0)) {
                di5.a editContentListener = timeEditorItemContainer.getTimeEditIcon().getEditContentListener();
                if (editContentListener != null) {
                    editContentListener.invoke();
                    return;
                }
                return;
            }
            if (!this.f433636d) {
                TimeEditorItemContainer.j(timeEditorItemContainer, itemView, true);
                return;
            }
            timeEditorItemContainer.p(timeEditorItemContainer.f165906w, false);
            di5.l timeEditMenuChangeListener2 = timeEditorItemContainer.getTimeEditMenuChangeListener();
            if (timeEditMenuChangeListener2 != null) {
                timeEditMenuChangeListener2.invoke(Boolean.FALSE);
            }
        }
    }
}
