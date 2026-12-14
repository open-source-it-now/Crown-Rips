.class public final Lexpo/modules/updates/c$a$b;
.super Lexpo/modules/updates/c$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/updates/c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:LV7/p$d;


# direct methods
.method public constructor <init>(LV7/p$d;)V
    .locals 2

    .line 1
    const-string v0, "reason"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lexpo/modules/updates/c$a$d;->a:Lexpo/modules/updates/c$a$d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v0, v1}, Lexpo/modules/updates/c$a;-><init>(Lexpo/modules/updates/c$a$d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lexpo/modules/updates/c$a$b;->b:LV7/p$d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()LV7/p$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/c$a$b;->b:LV7/p$d;

    .line 2
    .line 3
    return-object p0
.end method
