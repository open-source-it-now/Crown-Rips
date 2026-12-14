.class public final Lexpo/modules/updates/UpdatesModule$u;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/updates/UpdatesModule;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final a:Lexpo/modules/updates/UpdatesModule$u;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lexpo/modules/updates/UpdatesModule$u;

    .line 2
    .line 3
    invoke-direct {v0}, Lexpo/modules/updates/UpdatesModule$u;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lexpo/modules/updates/UpdatesModule$u;->a:Lexpo/modules/updates/UpdatesModule$u;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lkotlin/reflect/o;
    .locals 0

    .line 1
    const-class p0, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lexpo/modules/updates/UpdatesModule$u;->a()Lkotlin/reflect/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
