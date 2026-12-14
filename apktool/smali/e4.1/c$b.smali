.class public final Le4/c$b;
.super LA8/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/c;->m(Ljava/lang/Object;)LA8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Le4/c;


# direct methods
.method constructor <init>(Ljava/lang/Object;Le4/c;)V
    .locals 0

    .line 1
    iput-object p2, p0, Le4/c$b;->b:Le4/c;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LA8/b;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected c(Lkotlin/reflect/k;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Le4/c$b;->b:Le4/c;

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    invoke-static {p1, p2}, Le4/c;->a(Le4/c;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Le4/c$b;->b:Le4/c;

    .line 19
    .line 20
    invoke-virtual {p0}, Le4/c;->invalidateSelf()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
