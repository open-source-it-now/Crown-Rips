.class final Lr6/b$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/android/gms/tasks/OnFailureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr6/b;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:LV6/s;

.field final synthetic b:Lr6/b;


# direct methods
.method constructor <init>(LV6/s;Lr6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr6/b$b;->a:LV6/s;

    .line 2
    .line 3
    iput-object p2, p0, Lr6/b$b;->b:Lr6/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lr6/b$b;->a:LV6/s;

    .line 7
    .line 8
    iget-object p0, p0, Lr6/b$b;->b:Lr6/b;

    .line 9
    .line 10
    const-string v0, "none"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, v0, v1}, Lr6/b;->o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p1, p0}, LV6/s;->h(Ljava/util/Map;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
