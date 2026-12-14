.class public final Lr7/a$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lr7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:Lr7/a$c;

.field private static final b:Ljava/lang/Class;

.field private static final c:Z

.field private static final d:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr7/a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lr7/a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr7/a$c;->a:Lr7/a$c;

    .line 7
    .line 8
    const-class v0, Ljava/lang/Object;

    .line 9
    .line 10
    sput-object v0, Lr7/a$c;->b:Ljava/lang/Class;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    sput-boolean v0, Lr7/a$c;->c:Z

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
.method public a()Z
    .locals 0

    .line 1
    sget-boolean p0, Lr7/a$c;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public b()Ljava/lang/Class;
    .locals 0

    .line 1
    sget-object p0, Lr7/a$c;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Lh8/k;
    .locals 0

    .line 1
    sget-object p0, Lr7/a$c;->d:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method
