.class LC0/B$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LB0/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC0/B;->b(Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;)LB0/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Ljava/util/List;

.field final synthetic c:Ljava/util/List;

.field final synthetic d:Ljava/util/List;

.field final synthetic e:Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;

.field final synthetic f:LC0/B;


# direct methods
.method constructor <init>(LC0/B;Ljava/util/List;Ljava/util/List;Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC0/B$a;->f:LC0/B;

    .line 2
    .line 3
    iput-object p2, p0, LC0/B$a;->c:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LC0/B$a;->d:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, LC0/B$a;->e:Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, LC0/B$a;->a:Ljava/util/List;

    .line 13
    .line 14
    iput-object p3, p0, LC0/B$a;->b:Ljava/util/List;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/B$a;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMaxTimePerTaskInUiThreadMillis()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/B$a;->e:Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;->getMaxTimePerTaskInUiThreadMillis()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTotalTimeInUiThreadMillis()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/B$a;->e:Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/chromium/support_lib_boundary/WebViewStartUpResultBoundaryInterface;->getTotalTimeInUiThreadMillis()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
