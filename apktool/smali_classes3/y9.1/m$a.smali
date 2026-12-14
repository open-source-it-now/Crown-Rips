.class public final Ly9/m$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly9/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:Ly9/m$a;

.field private static final b:Ly9/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly9/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly9/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly9/m$a;->a:Ly9/m$a;

    .line 7
    .line 8
    new-instance v0, Ly9/m$a$a;

    .line 9
    .line 10
    invoke-direct {v0}, Ly9/m$a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Ly9/m$a;->b:Ly9/m;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Ly9/m;
    .locals 0

    .line 1
    sget-object p0, Ly9/m$a;->b:Ly9/m;

    .line 2
    .line 3
    return-object p0
.end method
