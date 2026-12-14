.class public Lv4/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lv4/i;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lv4/a;

.field private final c:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv4/f;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput p2, p0, Lv4/f;->c:I

    .line 7
    .line 8
    new-instance p2, Lv4/a;

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-direct {p2, v0}, Lv4/a;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lv4/f;->b:Lv4/a;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p2, p0}, Lv4/a;->a(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public get()Lv4/h;
    .locals 10

    .line 1
    new-instance v0, Lv4/e;

    .line 2
    .line 3
    new-instance v1, Lv4/g;

    .line 4
    .line 5
    iget-object v2, p0, Lv4/f;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lv4/f;->b:Lv4/a;

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Lv4/g;-><init>(Landroid/content/Context;Lv4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lv4/b;

    .line 13
    .line 14
    iget-object v3, p0, Lv4/f;->a:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v4, p0, Lv4/f;->b:Lv4/a;

    .line 17
    .line 18
    invoke-direct {v2, v3, v4}, Lv4/b;-><init>(Landroid/content/Context;Lv4/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lv4/l;

    .line 22
    .line 23
    invoke-direct {v3}, Lv4/l;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v4, Lv4/c;

    .line 27
    .line 28
    iget-object v5, p0, Lv4/f;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-direct {v4, v5}, Lv4/c;-><init>(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    new-instance v5, Lv4/j;

    .line 34
    .line 35
    iget p0, p0, Lv4/f;->c:I

    .line 36
    .line 37
    invoke-direct {v5, p0}, Lv4/j;-><init>(I)V

    .line 38
    .line 39
    .line 40
    new-instance p0, Lv4/d;

    .line 41
    .line 42
    invoke-direct {p0}, Lv4/d;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v6, Lv4/k;

    .line 46
    .line 47
    invoke-direct {v6}, Lv4/k;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v7, Lv4/l;

    .line 51
    .line 52
    invoke-direct {v7}, Lv4/l;-><init>()V

    .line 53
    .line 54
    .line 55
    const/16 v8, 0x8

    .line 56
    .line 57
    new-array v8, v8, [Lv4/h;

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    aput-object v1, v8, v9

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    aput-object v2, v8, v1

    .line 64
    .line 65
    const/4 v1, 0x2

    .line 66
    aput-object v3, v8, v1

    .line 67
    .line 68
    const/4 v1, 0x3

    .line 69
    aput-object v4, v8, v1

    .line 70
    .line 71
    const/4 v1, 0x4

    .line 72
    aput-object v5, v8, v1

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    aput-object p0, v8, v1

    .line 76
    .line 77
    const/4 p0, 0x6

    .line 78
    aput-object v6, v8, p0

    .line 79
    .line 80
    const/4 p0, 0x7

    .line 81
    aput-object v7, v8, p0

    .line 82
    .line 83
    invoke-direct {v0, v8}, Lv4/e;-><init>([Lv4/h;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method
