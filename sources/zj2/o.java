package zj2;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import bk2.y1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import ph5.c0;
import ph5.n0;
import pp2.f5;
import wq4.cd5;
import wq4.kf5;
import y64.f0;

/* loaded from: classes9.dex */
public final class o extends d72.b {

    /* renamed from: m */
    public final String f445250m;

    /* renamed from: n */
    public View f445251n;

    /* renamed from: o */
    public ImageView f445252o;

    /* renamed from: p */
    public ViewGroup f445253p;

    /* renamed from: q */
    public TextView f445254q;

    /* renamed from: r */
    public TextureView f445255r;

    /* renamed from: s */
    public y64.c f445256s;

    /* renamed from: t */
    public boolean f445257t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f445250m = "ReplayThumbController";
    }

    public static final float N3(o oVar, SeekBar seekBar) {
        oVar.getClass();
        float intrinsicWidth = ah0.v.s(seekBar)[0] + seekBar.getThumb().getBounds().left + (seekBar.getThumb().getIntrinsicWidth() / 2.0f);
        kotlin.jvm.internal.o.d(oVar.f445253p);
        return intrinsicWidth - (r2.getMeasuredWidth() / 2.0f);
    }

    public static final float O3(o oVar, SeekBar seekBar) {
        oVar.getClass();
        int i16 = ah0.v.s(seekBar)[1];
        kotlin.jvm.internal.o.d(oVar.f445251n);
        return (i16 - r1.getMeasuredHeight()) - a3.f181960a.getResources().getDimension(R.dimen.d7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P3(o oVar, SeekBar seekBar) {
        int iB = fi5.d.b((seekBar.getProgress() / seekBar.getMax()) * ((dk2.j) oVar.business(dk2.j.class)).F3());
        TextView textView = oVar.f445254q;
        boolean z16 = false;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = oVar.f445254q;
        if (textView2 != null) {
            xi0.l lVar = xi0.m.f423963a;
            textView2.setText(iB >= 3600 ? xi0.l.a(lVar, iB, ":", true, false, false, 24, null) : xi0.l.a(lVar, iB, ":", false, false, false, 24, null));
        }
        com.tencent.mm.protobuf.e eVar = null;
        if (oVar.f445257t) {
            y64.c cVar = oVar.f445256s;
            if (cVar != null && ((f0) cVar).getCurrentState() == 4) {
                y64.c cVar2 = oVar.f445256s;
                long playerBufferedDurationMs = cVar2 != null ? ((f0) cVar2).getPlayerBufferedDurationMs() : 0L;
                int i16 = iB * 1000;
                if (playerBufferedDurationMs >= i16) {
                    y64.c cVar3 = oVar.f445256s;
                    if (cVar3 != null) {
                        ImageView imageView = oVar.f445252o;
                        if (imageView != null) {
                            imageView.setVisibility(4);
                        }
                        TextureView textureView = oVar.f445255r;
                        if (!(textureView instanceof View)) {
                            textureView = null;
                        }
                        if (textureView != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            TextureView textureView2 = textureView;
                            ie0.a.d(textureView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "updateThumbContent", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            textureView.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(textureView2, "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "updateThumbContent", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        ((f0) cVar3).seekTo(i16);
                        LinkedList linkedList = ((dk2.o) oVar.business(dk2.o.class)).f212152h;
                        ListIterator listIterator = linkedList.listIterator(linkedList.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                break;
                            }
                            Object objPrevious = listIterator.previous();
                            if (((kf5) objPrevious).getInteger(1) <= iB) {
                                eVar = objPrevious;
                                break;
                            }
                        }
                        kf5 kf5Var = (kf5) eVar;
                        if (kf5Var != null) {
                            oVar.R3(kf5Var.getInteger(2) > kf5Var.getInteger(0));
                        }
                        ViewGroup viewGroup = oVar.f445253p;
                        if (viewGroup != null && viewGroup.isShown()) {
                            y64.c cVar4 = oVar.f445256s;
                            if (cVar4 != null && ((f0) cVar4).getCurrentState() == 4) {
                                z16 = true;
                            }
                            if (z16) {
                                ViewGroup viewGroup2 = oVar.f445253p;
                                kotlin.jvm.internal.o.d(viewGroup2);
                                float width = viewGroup2.getWidth();
                                kotlin.jvm.internal.o.d(oVar.f445253p);
                                float height = width / r2.getHeight();
                                y64.c cVar5 = oVar.f445256s;
                                kotlin.jvm.internal.o.d(cVar5);
                                float videoWidth = ((f0) cVar5).getVideoWidth();
                                kotlin.jvm.internal.o.d(oVar.f445256s);
                                float videoHeight = videoWidth / ((f0) r3).getVideoHeight();
                                if (videoHeight > height) {
                                    TextureView textureView3 = oVar.f445255r;
                                    if (textureView3 != null) {
                                        kotlin.jvm.internal.o.d(oVar.f445253p);
                                        float height2 = r4.getHeight() * videoHeight;
                                        kotlin.jvm.internal.o.d(oVar.f445253p);
                                        textureView3.setScaleX(height2 / r2.getWidth());
                                    }
                                    TextureView textureView4 = oVar.f445255r;
                                    if (textureView4 == null) {
                                        return;
                                    }
                                    textureView4.setScaleY(1.0f);
                                    return;
                                }
                                TextureView textureView5 = oVar.f445255r;
                                if (textureView5 != null) {
                                    textureView5.setScaleX(1.0f);
                                }
                                TextureView textureView6 = oVar.f445255r;
                                if (textureView6 == null) {
                                    return;
                                }
                                kotlin.jvm.internal.o.d(oVar.f445253p);
                                kotlin.jvm.internal.o.d(oVar.f445253p);
                                textureView6.setScaleY((r3.getWidth() / videoHeight) / r0.getHeight());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        TextureView textureView7 = oVar.f445255r;
        if (textureView7 != null) {
            textureView7.setVisibility(8);
        }
        dk2.o oVar2 = (dk2.o) oVar.business(dk2.o.class);
        CopyOnWriteArrayList copyOnWriteArrayList = oVar2.f212151g;
        if (!copyOnWriteArrayList.isEmpty()) {
            cd5 cd5Var = (cd5) n0.g0(copyOnWriteArrayList);
            if (iB > (cd5Var != null ? cd5Var.getInteger(0) : 0) && oVar2.f212155n) {
                oVar2.A3(null);
                oVar2.f212155n = false;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            int i17 = Integer.MAX_VALUE;
            int i18 = 0;
            int i19 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                int iAbs = Math.abs(((cd5) next).getInteger(0) - iB);
                if (iAbs < i17) {
                    i18 = i19;
                    i17 = iAbs;
                }
                i19 = i26;
            }
            eVar = (cd5) copyOnWriteArrayList.get(i18);
        }
        if (eVar != null) {
            ImageView imageView2 = oVar.f445252o;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(eVar.getString(1), f40.f119622f));
            cVarA.f247285d = new n(oVar);
            cVarA.f();
            return;
        }
        ImageView imageView3 = oVar.f445252o;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        TextView textView3 = oVar.f445254q;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public final void Q3() {
        View view = this.f445251n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "hideThumb", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "hideThumb", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vf vfVar = (vf) E3(vf.class);
        if (vfVar != null) {
            vfVar.K0(0);
        }
    }

    public final void R3(boolean z16) {
        Context context = a3.f181960a;
        ViewGroup viewGroup = this.f445253p;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        if (z16 == (layoutParams.width > layoutParams.height)) {
            return;
        }
        if (z16) {
            layoutParams.width = (int) context.getResources().getDimension(R.dimen.c7);
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.by);
        } else {
            layoutParams.width = (int) context.getResources().getDimension(R.dimen.by);
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.c7);
        }
        ViewGroup viewGroup2 = this.f445253p;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setLayoutParams(layoutParams);
    }

    public final void S3(boolean z16) {
        this.f445257t = z16;
        View view = this.f445251n;
        if (view != null) {
            view.measure(0, 0);
        }
        View view2 = this.f445251n;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "showThumb", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "showThumb", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vf vfVar = (vf) E3(vf.class);
        if (vfVar != null) {
            vfVar.K0(8);
        }
    }

    public final void T3(float f16, float f17) {
        View view = this.f445251n;
        if (view != null) {
            view.setX(f16);
        }
        View view2 = this.f445251n;
        if (view2 == null) {
            return;
        }
        view2.setY(f17);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        oa0.q qVar = (oa0.q) bv4.n0.c(oa0.q.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f445256s = ((na0.q) qVar).aa(context);
        ((dk2.o) business(dk2.o.class)).A3(new k(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        y64.c cVar = this.f445256s;
        if (cVar != null) {
            cVar.release();
        }
        this.f445256s = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.lyu);
        kotlin.jvm.internal.o.d(viewGroup);
        viewGroup.getVisibility();
        this.f445251n = viewGroup.findViewById(R.id.o78);
        this.f445252o = (ImageView) viewGroup.findViewById(R.id.l47);
        this.f445253p = (ViewGroup) viewGroup.findViewById(R.id.o6y);
        this.f445254q = (TextView) viewGroup.findViewById(R.id.lc3);
        TextureView textureView = (TextureView) viewGroup.findViewById(R.id.o74);
        this.f445255r = textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(new j(this));
        }
        y1 y1Var = (y1) E3(y1.class);
        if (y1Var != null) {
            l lVar = new l(this);
            FinderLiveReplaySeekbar finderLiveReplaySeekbar = y1Var.f16814q;
            finderLiveReplaySeekbar.getClass();
            ((ArrayList) finderLiveReplaySeekbar.f118033p).add(lVar);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        View view = this.f445251n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "onViewUnmount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/controller/ReplayThumbController", "onViewUnmount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = this.f445252o;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        this.f445251n = null;
        this.f445252o = null;
        this.f445253p = null;
        this.f445254q = null;
        this.f445257t = false;
        this.f445255r = null;
    }
}
