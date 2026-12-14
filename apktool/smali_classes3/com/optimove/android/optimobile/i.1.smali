.class public final synthetic Lcom/optimove/android/optimobile/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public final synthetic d:Ljava/net/URL;

.field public final synthetic e:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;


# direct methods
.method public synthetic constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/i;->a:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/i;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/optimobile/i;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/optimove/android/optimobile/i;->d:Ljava/net/URL;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/optimove/android/optimobile/i;->e:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/i;->a:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/optimobile/i;->b:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/optimove/android/optimobile/i;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/optimove/android/optimobile/i;->d:Ljava/net/URL;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/optimove/android/optimobile/i;->e:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, p0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->a(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
