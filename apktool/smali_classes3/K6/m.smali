.class public final synthetic LK6/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK6/m;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LK6/m;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LK6/m;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, LK6/m;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    check-cast p1, LK6/q;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lexpo/modules/fetch/NativeResponse;->f1(Ljava/util/List;Lkotlin/jvm/functions/Function1;LK6/q;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
