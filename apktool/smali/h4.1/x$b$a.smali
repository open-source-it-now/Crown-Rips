.class public final Lh4/x$b$a;
.super Lh4/x$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh4/x$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/facebook/react/uimanager/v;

.field private final b:Lcom/facebook/react/uimanager/v;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;)V
    .locals 1

    .line 1
    const-string v0, "x"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "y"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, Lh4/x$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lh4/x$b$a;->a:Lcom/facebook/react/uimanager/v;

    .line 16
    .line 17
    iput-object p2, p0, Lh4/x$b$a;->b:Lcom/facebook/react/uimanager/v;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/x$b$a;->a:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/x$b$a;->b:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method
