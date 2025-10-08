package yb1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.y;
import bv4.w;
import com.google.android.gms.common.internal.ImagesContract;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.share.widget.WxaShareMessagePage;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rn0.o;
import vt0.k0;
import vt0.l0;
import vt0.m0;
import vt0.n0;
import wt0.q;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes14.dex */
public class j extends w implements n0 {

    /* renamed from: d */
    public final Map f433596d = new ConcurrentHashMap();

    /* renamed from: e */
    public final Map f433597e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Map f433598f = new ConcurrentHashMap();

    /* renamed from: g */
    public final Map f433599g = new ConcurrentHashMap();

    public j() {
        Ba(1, new e(this));
    }

    public final void Ba(int i16, i iVar) {
        this.f433598f.put(Integer.valueOf(i16), iVar);
        Integer numValueOf = Integer.valueOf(i16);
        Map map = this.f433599g;
        if (map.containsKey(numValueOf)) {
            iVar.a((Bundle) map.get(Integer.valueOf(i16)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View aa(Context context, Bundle bundle, boolean z16, m0 m0Var) {
        nh5.a.d(null, context);
        WxaShareMessagePage wxaShareMessagePage = new WxaShareMessagePage(context);
        if (bundle != null) {
            int i16 = bundle.getInt("key_biz", 2);
            boolean z17 = bundle.getBoolean("is_video", false);
            if (o.b(i16) || z17) {
                wxaShareMessagePage.f83668s = true;
                ViewGroup.LayoutParams layoutParams = wxaShareMessagePage.f83657e.getLayoutParams();
                layoutParams.width = is4.a.b(wxaShareMessagePage.getContext(), 112);
                layoutParams.height = is4.a.b(wxaShareMessagePage.getContext(), 63);
                wxaShareMessagePage.f83657e.setLayoutParams(layoutParams);
                wxaShareMessagePage.f83657e.setScaleType(ImageView.ScaleType.CENTER_CROP);
                ViewGroup.LayoutParams layoutParams2 = wxaShareMessagePage.f83658f.getLayoutParams();
                layoutParams2.width = is4.a.b(wxaShareMessagePage.getContext(), 112);
                layoutParams2.height = is4.a.b(wxaShareMessagePage.getContext(), 63);
                wxaShareMessagePage.f83658f.setLayoutParams(layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = wxaShareMessagePage.f83667r.getLayoutParams();
                layoutParams3.width = is4.a.b(wxaShareMessagePage.getContext(), 112);
                layoutParams3.height = is4.a.b(wxaShareMessagePage.getContext(), 63);
                wxaShareMessagePage.f83667r.setLayoutParams(layoutParams3);
                if (i16 == 0) {
                    wxaShareMessagePage.f83663n.setImageResource(R.raw.my_life_around_default_icon);
                    wxaShareMessagePage.f83658f.setImageResource(R.raw.app_msg_share_nearby_life_default);
                } else if (1 == i16 || z17) {
                    String string = bundle.getString("key_footer_icon", "");
                    if (!x8.K0(string)) {
                        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(string, new zb1.d(wxaShareMessagePage, z17));
                    }
                }
                String string2 = bundle.getString("key_footer_text", "");
                String string3 = bundle.getString("key_footer_text_default", "");
                if (!string2.isEmpty()) {
                    wxaShareMessagePage.f83664o.setText(string2);
                } else if (!string3.isEmpty()) {
                    wxaShareMessagePage.f83664o.setText(string3);
                }
            }
        }
        if (z16 && !(((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_group_todo_disable, 0) == 1)) {
            wxaShareMessagePage.f83660h.setVisibility(0);
        } else {
            wxaShareMessagePage.f83660h.setVisibility(8);
        }
        wxaShareMessagePage.f83666q = m0Var;
        if (context instanceof y) {
            ((y) context).getLifecycle().a(wxaShareMessagePage);
        }
        return wxaShareMessagePage;
    }

    public final void da(l0 l0Var, int i16) {
        if (l0Var != null) {
            l0Var.a(i16);
        }
    }

    public q fa(int i16, int i17) {
        return ga(i16, i17, k0.DECODE_TYPE_DEFAULT);
    }

    public q ga(int i16, int i17, k0 k0Var) {
        q qVar;
        String str = String.format("%d-%d-dp", Integer.valueOf(i16), Integer.valueOf(i17));
        SoftReference softReference = (SoftReference) ((ConcurrentHashMap) this.f433596d).get(str);
        if (softReference == null || (qVar = (q) softReference.get()) == null) {
            synchronized (this) {
                SoftReference softReference2 = (SoftReference) ((ConcurrentHashMap) this.f433596d).get(str);
                if (softReference2 != null) {
                    q qVar2 = (q) softReference2.get();
                    qVar = qVar2;
                    if (qVar2 == null) {
                    }
                }
                xb1.a aVar = new xb1.a(is4.a.b(a3.f181960a, i16), is4.a.b(a3.f181960a, i17));
                aVar.f422168f = k0Var;
                ((ConcurrentHashMap) this.f433596d).put(str, new SoftReference(aVar));
                qVar = aVar;
            }
        }
        return qVar;
    }

    public synchronized void ma(int i16, Bundle bundle) {
        i iVar = (i) ((ConcurrentHashMap) this.f433598f).get(Integer.valueOf(i16));
        if (iVar != null) {
            iVar.a(bundle);
        }
        ((ConcurrentHashMap) this.f433599g).put(Integer.valueOf(i16), bundle);
        m2.j("MicroMsg.WxaShareMessageService", "onAction(%d, %s)", Integer.valueOf(i16), bundle);
    }

    public boolean sa(String str, View view, Bundle bundle, l0 l0Var) {
        Bitmap bitmapF;
        Bitmap bitmapF2 = null;
        nh5.a.d(null, view);
        nh5.a.d(null, bundle);
        if (!(view instanceof WxaShareMessagePage)) {
            return false;
        }
        m2.j("MicroMsg.WxaShareMessageService", "onBindView(%s, %s)", str, Integer.valueOf(view.hashCode()));
        WxaShareMessagePage wxaShareMessagePage = (WxaShareMessagePage) view;
        boolean z16 = bundle.getBoolean("is_dynamic_page");
        wxaShareMessagePage.setTitle(bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ""));
        boolean z17 = bundle.getBoolean("is_video", false);
        int i16 = bundle.getInt("sub_type", 0);
        if (z17 || i16 == 1) {
            wxaShareMessagePage.getVideoIcon().setVisibility(0);
        } else {
            wxaShareMessagePage.getVideoIcon().setVisibility(8);
        }
        if (!z16) {
            wxaShareMessagePage.getCoverImageView().setVisibility(0);
            byte[] byteArray = bundle.getByteArray(ImagesContract.IMAGE_DATA);
            if (byteArray != null && byteArray.length > 0) {
                int length = byteArray.length;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(length));
                arrayList.add(0);
                arrayList.add(byteArray);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/share/api/WxaShareMessageService", "onBindView", "(Ljava/lang/String;Landroid/view/View;Landroid/os/Bundle;Lcom/tencent/mm/modelappbrand/IWxaShareMessageService$OnLoadImageResult;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/appbrand/share/api/WxaShareMessageService", "onBindView", "(Ljava/lang/String;Landroid/view/View;Landroid/os/Bundle;Lcom/tencent/mm/modelappbrand/IWxaShareMessageService$OnLoadImageResult;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                if (bitmapDecodeByteArray != null && !bitmapDecodeByteArray.isRecycled()) {
                    wxaShareMessagePage.setImageData(bitmapDecodeByteArray);
                    da(l0Var, 0);
                    return true;
                }
            }
            String string = bundle.getString("delay_load_img_path");
            if (z17) {
                String string2 = bundle.getString("video_path");
                String string3 = bundle.getString("video_thumb_path");
                if (!x8.K0(string3)) {
                    Bitmap bitmapF3 = wt0.d0.f417016a.f(string3, null);
                    if (bitmapF3 != null && !bitmapF3.isRecycled()) {
                        wxaShareMessagePage.setImageData(bitmapF3);
                        da(l0Var, 0);
                        return true;
                    }
                    wxaShareMessagePage.b();
                    da(l0Var, 1);
                }
                if (!x8.K0(string2)) {
                    wxaShareMessagePage.getCoverImageView().setOnClickListener(new f(this));
                }
            } else if (x8.K0(string)) {
                String string4 = bundle.getString("image_url");
                if (string4 != null && (string4.startsWith("http://") || string4.startsWith("https://"))) {
                    wxaShareMessagePage.setOnLoadImageResult(l0Var);
                    wxaShareMessagePage.setImageUrl(string4);
                } else {
                    if (string4 != null && string4.startsWith("file://") && (bitmapF = wt0.d0.f417016a.f(string4, null)) != null && !bitmapF.isRecycled()) {
                        wxaShareMessagePage.setImageData(bitmapF);
                        da(l0Var, 0);
                        return true;
                    }
                    wxaShareMessagePage.b();
                    da(l0Var, 1);
                }
            } else {
                if (!string.startsWith("delayLoadFile://")) {
                    bitmapF2 = wt0.d0.f417016a.f(string, null);
                    m2.j("MicroMsg.WxaShareMessageService", "findCachedLocal(%s)", string);
                } else if (((ConcurrentHashMap) this.f433599g).containsKey(2)) {
                    bitmapF2 = x.d0(string.replace("delayLoadFile://", ""));
                    m2.j("MicroMsg.WxaShareMessageService", "getBitmapNative(%s)", string);
                }
                if (bitmapF2 != null) {
                    if (bitmapF2.isRecycled()) {
                        wxaShareMessagePage.setOnLoadImageResult(l0Var);
                        wxaShareMessagePage.setImageUrl(string);
                    } else {
                        wxaShareMessagePage.setImageData(bitmapF2);
                        da(l0Var, 0);
                    }
                    return true;
                }
                m2.j("MicroMsg.WxaShareMessageService", "delay loadImage(%s)", string);
                wxaShareMessagePage.getLoadingView().setVisibility(0);
                wxaShareMessagePage.getErrorImageView().setVisibility(4);
                wxaShareMessagePage.getCoverImageView().setVisibility(4);
                wxaShareMessagePage.getLoadingView().e();
                Ba(2, new h(this, wxaShareMessagePage, l0Var));
            }
        }
        return true;
    }

    public void ya(String str, View view) {
        nh5.a.d(null, view);
        if (view instanceof WxaShareMessagePage) {
            m2.j("MicroMsg.WxaShareMessageService", "onUnbindView(%s, %s)", str, Integer.valueOf(view.hashCode()));
            ((ConcurrentHashMap) this.f433598f).remove(2);
        }
    }
}
