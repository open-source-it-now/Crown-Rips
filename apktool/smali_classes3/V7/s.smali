.class public final synthetic LV7/s;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LV7/u;

.field public final synthetic b:Lexpo/modules/updates/d;


# direct methods
.method public synthetic constructor <init>(LV7/u;Lexpo/modules/updates/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV7/s;->a:LV7/u;

    .line 5
    .line 6
    iput-object p2, p0, LV7/s;->b:Lexpo/modules/updates/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/s;->a:LV7/u;

    .line 2
    .line 3
    iget-object p0, p0, LV7/s;->b:Lexpo/modules/updates/d;

    .line 4
    .line 5
    check-cast p1, LQ7/a;

    .line 6
    .line 7
    check-cast p2, Ljava/io/File;

    .line 8
    .line 9
    invoke-static {v0, p0, p1, p2}, LV7/u;->w(LV7/u;Lexpo/modules/updates/d;LQ7/a;Ljava/io/File;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
