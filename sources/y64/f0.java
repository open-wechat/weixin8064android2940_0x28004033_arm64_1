package y64;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerFactory;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPSurface;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.proxy.ITPPlayerProxy;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import com.tencent.thumbplayer.api.report.ITPBusinessReportManager;
import com.tencent.thumbplayer.api.reportv2.ITPExtendReportController;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer;
import com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader;
import com.tencent.thumbplayer.log.TPLoggerContext;
import i90.p0;
import java.util.Map;
import kotlin.jvm.internal.o;
import y64.f0;

/* loaded from: classes14.dex */
public class f0 implements ITPPlayer, c {

    /* renamed from: a */
    public final ITPPlayer f432406a;

    /* renamed from: b */
    public boolean f432407b;

    /* renamed from: c */
    public boolean f432408c;

    /* renamed from: d */
    public boolean f432409d;

    /* renamed from: e */
    public boolean f432410e;

    /* renamed from: f */
    public ITPPlayerListener.IOnInfoListener f432411f;

    /* renamed from: g */
    public long f432412g;

    /* renamed from: h */
    public long f432413h;

    /* renamed from: i */
    public String f432414i = "";

    /* renamed from: j */
    public String f432415j;

    /* renamed from: k */
    public ITPAssetResourceLoader f432416k;

    /* renamed from: l */
    public Surface f432417l;

    /* renamed from: m */
    public int f432418m;

    /* renamed from: n */
    public ITPPlayerListener.IOnInfoListener f432419n;

    /* renamed from: o */
    public z64.a f432420o;

    /* renamed from: p */
    public final ITPPlayerListener.IOnStateChangeListener f432421p;

    /* renamed from: q */
    public ITPPlayerListener.IOnStateChangeListener f432422q;

    public f0(Context context, Looper looper) {
        new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.thumbplayer.player.MMTPPlayer$lifecycleEventObserver$1
            @Override // androidx.lifecycle.v
            public void onStateChanged(y source, m event) {
                o.g(source, "source");
                o.g(event, "event");
                if (event == m.ON_DESTROY) {
                    source.getLifecycle().c(this);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(source);
                    sb6.append(" ON_DESTROY  state:");
                    f0 f0Var = this.f164499d;
                    sb6.append(f0Var.getCurrentState());
                    sb6.append(" null");
                    f0Var.getClass();
                    m2.j("MMTPPlayer#" + this, sb6.toString(), null);
                    f0Var.getClass();
                }
            }
        };
        e0 e0Var = new e0(this);
        this.f432421p = e0Var;
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null && fragmentActivity.getLifecycle().b() == androidx.lifecycle.n.DESTROYED) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.s(e(), "can't create player in invalid state:" + fragmentActivity.getLifecycle().b(), null);
        }
        ITPPlayer iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(context, looper, null);
        kotlin.jvm.internal.o.f(iTPPlayerCreateTPPlayer, "createTPPlayer(...)");
        this.f432406a = iTPPlayerCreateTPPlayer;
        iTPPlayerCreateTPPlayer.setOnPlayerStateChangeListener(e0Var);
        m2.o(e(), "create tp player instance", new Object[0]);
    }

    public final void a() {
        m2.j(e(), "resetData setDataSource false", null);
        this.f432414i = "";
        this.f432408c = false;
        this.f432409d = false;
        this.f432412g = 0L;
        this.f432413h = 0L;
        this.f432410e = false;
        this.f432419n = null;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void addAudioTrackSource(String str, String str2) {
        this.f432406a.addAudioTrackSource(str, str2);
        m2.j(e(), "addAudioTrackSource url:" + str + " name:" + str2, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void addSubtitleSource(String url, String str, String name) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(name, "name");
        this.f432406a.addSubtitleSource(url, str, name);
        m2.j(e(), "addSubtitleSource url:" + url + " mimeType:" + str + " name:" + name, null);
    }

    public void b(z64.a filter) {
        kotlin.jvm.internal.o.g(filter, "filter");
        this.f432420o = filter;
        setOnAudioProcessFrameOutputListener(new w(this));
    }

    public final void c(String str, di5.a aVar) {
        if (this.f432408c) {
            m2.e(e(), "already setDataSource " + str, null);
            return;
        }
        this.f432408c = true;
        this.f432412g = System.currentTimeMillis();
        m2.o(e(), "setDataSource with " + str, new Object[0]);
        aVar.invoke();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void captureVideo(TPCaptureParams tPCaptureParams, TPCaptureCallBack tPCaptureCallBack) {
        this.f432406a.captureVideo(tPCaptureParams, tPCaptureCallBack);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        return this.f432406a.configBufferDurationAsync(i16, j16, j17, j18);
    }

    public void d(String mediaId, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f432414i = mediaId;
        this.f432415j = str;
        m2.j(e(), "setMediaId " + mediaId + " downloadFlag:" + str, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void deselectTrack(int i16, long j16) {
        this.f432406a.deselectTrack(i16, j16);
        m2.j(e(), "deselectTrack index:" + i16 + " opaque:" + j16, null);
    }

    public final String e() {
        return "MicroMsg.TP.MMTPPlayer@" + hashCode();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void enableTPAssetResourceLoader(ITPAssetResourceLoaderListener iTPAssetResourceLoaderListener, Looper looper) {
        this.f432406a.enableTPAssetResourceLoader(iTPAssetResourceLoaderListener, looper);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getAutoExpendBufferCount() {
        return this.f432406a.getAutoExpendBufferCount();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxReadDurationPosMs() {
        return this.f432406a.getBufferIOMaxReadDurationPosMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxReadFileOffset() {
        return this.f432406a.getBufferIOMaxReadFileOffset();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxWriteDurationPosMs() {
        return this.f432406a.getBufferIOMaxWriteDurationPosMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferIOMaxWriteFileOffset() {
        return this.f432406a.getBufferIOMaxWriteFileOffset();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getBufferPercent() {
        return this.f432406a.getBufferPercent();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferedDurationMs() {
        return this.f432406a.getBufferedDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getBufferedSize() {
        return this.f432406a.getBufferedSize();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getCurrentPositionMs() {
        return this.f432406a.getCurrentPositionMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getCurrentState() {
        return this.f432406a.getCurrentState();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getDurationMs() {
        return this.f432406a.getDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPExtendReportController getExtendReportController() {
        return this.f432406a.getExtendReportController();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getPlayableDurationMs() {
        return this.f432406a.getPlayableDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getPlayerBufferedDurationMs() {
        return this.f432406a.getPlayerBufferedDurationMs();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPPlayerProxy getPlayerProxy() {
        ITPPlayerProxy playerProxy = this.f432406a.getPlayerProxy();
        kotlin.jvm.internal.o.f(playerProxy, "getPlayerProxy(...)");
        return playerProxy;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getPlayerType() {
        return this.f432406a.getPlayerType();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public TPProgramInfo[] getProgramInfo() {
        TPProgramInfo[] programInfo = this.f432406a.getProgramInfo();
        kotlin.jvm.internal.o.f(programInfo, "getProgramInfo(...)");
        return programInfo;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public long getPropertyLong(int i16) {
        return this.f432406a.getPropertyLong(i16);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public String getPropertyString(int i16) {
        String propertyString = this.f432406a.getPropertyString(i16);
        kotlin.jvm.internal.o.f(propertyString, "getPropertyString(...)");
        return propertyString;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public ITPBusinessReportManager getReportManager() {
        return this.f432406a.getReportManager();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public TPTrackInfo[] getTrackInfo() {
        TPTrackInfo[] trackInfo = this.f432406a.getTrackInfo();
        kotlin.jvm.internal.o.f(trackInfo, "getTrackInfo(...)");
        return trackInfo;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getVideoHeight() {
        return this.f432406a.getVideoHeight();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public int getVideoWidth() {
        return this.f432406a.getVideoWidth();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void pause() {
        this.f432406a.pause();
        m2.j(e(), "pause", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void pauseDownload() {
        this.f432406a.pauseDownload();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void prepareAsync() {
        if (this.f432409d) {
            m2.j(e(), "already prepareAsync", null);
            return;
        }
        this.f432409d = true;
        if (this.f432420o != null) {
            setPlayerOptionalParam(new TPOptionalParam().buildLong(505, 1L));
            setPlayerOptionalParam(new TPOptionalParam().buildLong(305, 20));
        }
        this.f432406a.prepareAsync();
        m2.j(e(), "prepareAsync mediaId:" + this.f432414i, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void release() {
        this.f432406a.release();
        z64.a aVar = this.f432420o;
        if (aVar != null) {
            z64.b bVar = (z64.b) aVar;
            if (bVar.f442094d != 0) {
                ((up3.t) ((p0) n0.c(p0.class))).da(bVar.f442094d);
                bVar.f442094d = 0L;
                m2.j(bVar.f442093c, "release", null);
            }
        }
        this.f432420o = null;
        a();
        m2.j(e(), "release", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void reset() {
        this.f432406a.reset();
        a();
        m2.j(e(), "reset", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void resumeDownload() {
        this.f432406a.resumeDownload();
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void seekTo(int i16) {
        this.f432406a.seekTo(i16);
        m2.j(e(), "seekTo:" + i16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void selectProgram(int i16, long j16) {
        this.f432406a.selectProgram(i16, j16);
        m2.j(e(), "selectProgram index:" + i16 + " opaque:" + j16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void selectTrack(int i16, long j16) {
        this.f432406a.selectTrack(i16, j16);
        m2.j(e(), "selectTrack index:" + i16 + " opaque:" + j16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setAudioGainRatio(float f16) {
        this.f432406a.setAudioGainRatio(f16);
        m2.j(e(), "setAudioGainRatio " + this.f432407b, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setAudioNormalizeVolumeParams(String str) {
        this.f432406a.setAudioNormalizeVolumeParams(str);
        m2.j(e(), "setAudioNormalizeVolumeParams " + str, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setDataSource(String str) {
        c("url", new x(this, str));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setLoopback(boolean z16) {
        this.f432406a.setLoopback(z16);
        m2.j(e(), "setLoopback:" + z16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnAudioFrameOutputListener(ITPPlayerListener.IOnAudioFrameOutputListener iOnAudioFrameOutputListener) {
        this.f432406a.setOnAudioFrameOutputListener(iOnAudioFrameOutputListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnAudioProcessFrameOutputListener(ITPPlayerListener.IOnAudioProcessFrameOutputListener iOnAudioProcessFrameOutputListener) {
        this.f432406a.setOnAudioProcessFrameOutputListener(iOnAudioProcessFrameOutputListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnCompletionListener(ITPPlayerListener.IOnCompletionListener iOnCompletionListener) {
        this.f432406a.setOnCompletionListener(iOnCompletionListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnDemuxerListener(ITPPlayerListener.IOnDemuxerListener iOnDemuxerListener) {
        this.f432406a.setOnDemuxerListener(iOnDemuxerListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnDetailInfoListener(ITPPlayerListener.IOnDetailInfoListener iOnDetailInfoListener) {
        this.f432406a.setOnDetailInfoListener(iOnDetailInfoListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnErrorListener(ITPPlayerListener.IOnErrorListener iOnErrorListener) {
        this.f432406a.setOnErrorListener(iOnErrorListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnInfoListener(ITPPlayerListener.IOnInfoListener iOnInfoListener) {
        this.f432411f = iOnInfoListener;
        ITPPlayer iTPPlayer = this.f432406a;
        if (iOnInfoListener == null) {
            iTPPlayer.setOnInfoListener(null);
        } else {
            iTPPlayer.setOnInfoListener(new c0(this));
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnPlayerStateChangeListener(ITPPlayerListener.IOnStateChangeListener iOnStateChangeListener) {
        this.f432422q = iOnStateChangeListener;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnPreparedListener(ITPPlayerListener.IOnPreparedListener iOnPreparedListener) {
        this.f432406a.setOnPreparedListener(new d0(this, iOnPreparedListener));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSeekCompleteListener(ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        this.f432406a.setOnSeekCompleteListener(iOnSeekCompleteListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnStopAsyncCompleteListener(ITPPlayerListener.IOnStopAsyncCompleteListener iOnStopAsyncCompleteListener) {
        this.f432406a.setOnStopAsyncCompleteListener(iOnStopAsyncCompleteListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSubtitleDataListener(ITPPlayerListener.IOnSubtitleDataListener iOnSubtitleDataListener) {
        this.f432406a.setOnSubtitleDataListener(iOnSubtitleDataListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnSubtitleFrameOutListener(ITPPlayerListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener) {
        this.f432406a.setOnSubtitleFrameOutListener(iOnSubtitleFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoFrameOutListener(ITPPlayerListener.IOnVideoFrameOutListener iOnVideoFrameOutListener) {
        this.f432406a.setOnVideoFrameOutListener(iOnVideoFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoProcessFrameOutputListener(ITPPlayerListener.IOnVideoProcessFrameOutputListener iOnVideoProcessFrameOutputListener) {
        this.f432406a.setOnVideoProcessFrameOutputListener(iOnVideoProcessFrameOutputListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOnVideoSizeChangedListener(ITPPlayerListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener) {
        this.f432406a.setOnVideoSizeChangedListener(iOnVideoSizeChangedListener);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setOutputMute(boolean z16) {
        m2.o(e(), "setOutputMute " + z16, new Object[0]);
        this.f432406a.setOutputMute(z16);
        this.f432407b = z16;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setPlaySharpenSwitch() {
        this.f432406a.setPlaySharpenSwitch();
        m2.j(e(), "setPlaySharpenSwitch", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setPlaySpeedRatio(float f16) {
        this.f432406a.setPlaySpeedRatio(f16);
        m2.j(e(), "setPlaySpeedRatio " + f16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        this.f432406a.setPlayerOptionalParam(tPOptionalParam);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setRichMediaSynchronizer(ITPRichMediaSynchronizer iTPRichMediaSynchronizer) {
        this.f432406a.setRichMediaSynchronizer(iTPRichMediaSynchronizer);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setSurface(Surface surface) {
        this.f432406a.setSurface(surface);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.f432406a.setSurfaceHolder(surfaceHolder);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setTPSurface(TPSurface tPSurface) {
        this.f432406a.setTPSurface(tPSurface);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setVideoInfo(TPVideoInfo tPVideoInfo) {
        this.f432406a.setVideoInfo(tPVideoInfo);
        m2.j(e(), "setVideoInfo:" + tPVideoInfo, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void start() {
        this.f432406a.start();
        m2.j(e(), "start", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void stop() {
        this.f432406a.stop();
        a();
        m2.j(e(), "stop", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void stopAsync() {
        this.f432406a.stopAsync();
        m2.j(e(), "stopAsync", null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(String defUrl, long j16, TPVideoInfo tPVideoInfo) {
        kotlin.jvm.internal.o.g(defUrl, "defUrl");
        this.f432406a.switchDefinition(defUrl, j16, tPVideoInfo);
        m2.j(e(), "switchDefinition:" + defUrl + " id:" + j16 + " info:" + tPVideoInfo, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchHdrModeWithSurface(Surface surface, int i16) {
        this.f432406a.switchHdrModeWithSurface(surface, i16);
        m2.j(e(), "switchHdrModeWithSurface surface:" + surface + " hdrMode:" + i16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        this.f432406a.updateLoggerContext(tPLoggerContext);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void enableTPAssetResourceLoader(ITPAssetResourceLoader iTPAssetResourceLoader) {
        this.f432416k = iTPAssetResourceLoader;
        this.f432406a.enableTPAssetResourceLoader(iTPAssetResourceLoader);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setDataSource(String str, Map map) {
        c("url with header", new y(this, str, map));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setSurface(Surface surface, int i16) {
        this.f432406a.setSurface(surface, i16);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) {
        c("pfd", new z(this, parcelFileDescriptor));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void addAudioTrackSource(String str, String str2, TPDownloadParamData tPDownloadParamData) {
        this.f432406a.addAudioTrackSource(str, str2, tPDownloadParamData);
        m2.j(e(), "addAudioTrackSource url:" + str + " name:" + str2 + " data:" + tPDownloadParamData, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void addSubtitleSource(String url, String str, String name, TPDownloadParamData tPDownloadParamData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(name, "name");
        this.f432406a.addSubtitleSource(url, str, name, tPDownloadParamData);
        m2.j(e(), "addSubtitleSource url:" + url + " mimeType:" + str + " name:" + name + " data:" + tPDownloadParamData, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void seekTo(int i16, int i17) {
        this.f432406a.seekTo(i16, i17);
        m2.j(e(), "seekTo:" + i16 + " mode:" + i17, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        c("afd", new a0(this, assetFileDescriptor));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setLoopback(boolean z16, long j16, long j17) {
        this.f432406a.setLoopback(z16, j16, j17);
        m2.j(e(), "setLoopback:" + z16 + " start:" + j16 + " end:" + j17, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(String defUrl, long j16, TPVideoInfo tPVideoInfo, Map map) {
        kotlin.jvm.internal.o.g(defUrl, "defUrl");
        this.f432406a.switchDefinition(defUrl, j16, tPVideoInfo, (Map<String, String>) map);
        m2.j(e(), "header switchDefinition:" + defUrl + " id:" + j16 + " info:" + tPVideoInfo, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void setDataSource(ITPMediaAsset iTPMediaAsset) {
        c("mat", new b0(this, iTPMediaAsset));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(ITPMediaAsset mediaAsset, long j16, TPVideoInfo tPVideoInfo) {
        kotlin.jvm.internal.o.g(mediaAsset, "mediaAsset");
        this.f432406a.switchDefinition(mediaAsset, j16, tPVideoInfo);
        m2.j(e(), "header switchDefinition asset id:" + j16 + " info:" + tPVideoInfo, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(String defUrl, long j16, TPVideoInfo tPVideoInfo, int i16) {
        kotlin.jvm.internal.o.g(defUrl, "defUrl");
        this.f432406a.switchDefinition(defUrl, j16, tPVideoInfo, i16);
        m2.j(e(), "switchDefinition:" + defUrl + " id:" + j16 + " info:" + tPVideoInfo + " mode:" + i16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(String defUrl, long j16, TPVideoInfo tPVideoInfo, Map map, int i16) {
        kotlin.jvm.internal.o.g(defUrl, "defUrl");
        this.f432406a.switchDefinition(defUrl, j16, tPVideoInfo, map, i16);
        m2.j(e(), "header switchDefinition:" + defUrl + " id:" + j16 + " info:" + tPVideoInfo + " mode:" + i16, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayer
    public void switchDefinition(ITPMediaAsset mediaAsset, long j16, TPVideoInfo tPVideoInfo, int i16) {
        kotlin.jvm.internal.o.g(mediaAsset, "mediaAsset");
        this.f432406a.switchDefinition(mediaAsset, j16, tPVideoInfo, i16);
        m2.j(e(), "switchDefinition asset id:" + j16 + " info:" + tPVideoInfo + " mode:" + i16, null);
    }
}
