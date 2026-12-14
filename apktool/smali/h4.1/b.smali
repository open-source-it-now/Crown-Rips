.class public final Lh4/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh4/b$a;
    }
.end annotation


# static fields
.field public static final e:Lh4/b$a;


# instance fields
.field private final a:Lcom/facebook/react/uimanager/v;

.field private final b:Lcom/facebook/react/uimanager/v;

.field private final c:Lcom/facebook/react/uimanager/v;

.field private final d:Lcom/facebook/react/uimanager/v;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh4/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh4/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh4/b;->e:Lh4/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh4/b;->a:Lcom/facebook/react/uimanager/v;

    .line 5
    .line 6
    iput-object p2, p0, Lh4/b;->b:Lcom/facebook/react/uimanager/v;

    .line 7
    .line 8
    iput-object p3, p0, Lh4/b;->c:Lcom/facebook/react/uimanager/v;

    .line 9
    .line 10
    iput-object p4, p0, Lh4/b;->d:Lcom/facebook/react/uimanager/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/b;->d:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/b;->b:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/b;->c:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lcom/facebook/react/uimanager/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/b;->a:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    return-object p0
.end method
