.class public Lcom/facebook/react/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Landroid/app/Application;

.field private b:Lcom/facebook/react/L;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/i;-><init>(Landroid/app/Application;La4/a;)V

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;La4/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 3
    iput-object p2, p0, Lcom/facebook/react/i;->b:Lcom/facebook/react/L;

    .line 4
    iput-object p1, p0, Lcom/facebook/react/i;->a:Landroid/app/Application;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/ArrayList;
    .locals 19

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, La4/s;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, La4/s;-><init>(La4/a;)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lj6/p;

    .line 10
    .line 11
    invoke-direct {v2}, Lj6/p;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Lcom/reactnativecommunity/netinfo/f;

    .line 15
    .line 16
    invoke-direct {v3}, Lcom/reactnativecommunity/netinfo/f;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v4, Li8/m;

    .line 20
    .line 21
    invoke-direct {v4}, Li8/m;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v5, Lio/invertase/firebase/app/b;

    .line 25
    .line 26
    invoke-direct {v5}, Lio/invertase/firebase/app/b;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v6, Lio/invertase/firebase/messaging/u;

    .line 30
    .line 31
    invoke-direct {v6}, Lio/invertase/firebase/messaging/u;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v7, Lcom/reactnativegooglesignin/m;

    .line 35
    .line 36
    invoke-direct {v7}, Lcom/reactnativegooglesignin/m;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v8, Lio/sentry/react/r;

    .line 40
    .line 41
    invoke-direct {v8}, Lio/sentry/react/r;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v9, Lu6/c;

    .line 45
    .line 46
    invoke-direct {v9}, Lu6/c;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v10, Lcom/airbnb/android/react/lottie/i;

    .line 50
    .line 51
    invoke-direct {v10}, Lcom/airbnb/android/react/lottie/i;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v11, Lcom/appsflyer/reactnative/RNAppsFlyerPackage;

    .line 55
    .line 56
    invoke-direct {v11}, Lcom/appsflyer/reactnative/RNAppsFlyerPackage;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v12, Lcom/appsflyer/reactnative/PCAppsFlyerPackage;

    .line 60
    .line 61
    invoke-direct {v12}, Lcom/appsflyer/reactnative/PCAppsFlyerPackage;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v13, Lcom/facebook/reactnative/androidsdk/b;

    .line 65
    .line 66
    invoke-direct {v13}, Lcom/facebook/reactnative/androidsdk/b;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v14, Lt6/g;

    .line 70
    .line 71
    invoke-direct {v14}, Lt6/g;-><init>()V

    .line 72
    .line 73
    .line 74
    new-instance v15, Lcom/th3rdwave/safeareacontext/e;

    .line 75
    .line 76
    invoke-direct {v15}, Lcom/th3rdwave/safeareacontext/e;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v16, Lcl/json/c;

    .line 80
    .line 81
    invoke-direct/range {v16 .. v16}, Lcl/json/c;-><init>()V

    .line 82
    .line 83
    .line 84
    new-instance v17, Lcom/reactnativecommunity/webview/n;

    .line 85
    .line 86
    invoke-direct/range {v17 .. v17}, Lcom/reactnativecommunity/webview/n;-><init>()V

    .line 87
    .line 88
    .line 89
    move-object/from16 p0, v1

    .line 90
    .line 91
    const/16 v1, 0x11

    .line 92
    .line 93
    new-array v1, v1, [Lcom/facebook/react/M;

    .line 94
    .line 95
    const/16 v18, 0x0

    .line 96
    .line 97
    aput-object p0, v1, v18

    .line 98
    .line 99
    const/16 v18, 0x1

    .line 100
    .line 101
    aput-object v2, v1, v18

    .line 102
    .line 103
    const/4 v2, 0x2

    .line 104
    aput-object v3, v1, v2

    .line 105
    .line 106
    const/4 v2, 0x3

    .line 107
    aput-object v4, v1, v2

    .line 108
    .line 109
    const/4 v2, 0x4

    .line 110
    aput-object v5, v1, v2

    .line 111
    .line 112
    const/4 v2, 0x5

    .line 113
    aput-object v6, v1, v2

    .line 114
    .line 115
    const/4 v2, 0x6

    .line 116
    aput-object v7, v1, v2

    .line 117
    .line 118
    const/4 v2, 0x7

    .line 119
    aput-object v8, v1, v2

    .line 120
    .line 121
    const/16 v2, 0x8

    .line 122
    .line 123
    aput-object v9, v1, v2

    .line 124
    .line 125
    const/16 v2, 0x9

    .line 126
    .line 127
    aput-object v10, v1, v2

    .line 128
    .line 129
    const/16 v2, 0xa

    .line 130
    .line 131
    aput-object v11, v1, v2

    .line 132
    .line 133
    const/16 v2, 0xb

    .line 134
    .line 135
    aput-object v12, v1, v2

    .line 136
    .line 137
    const/16 v2, 0xc

    .line 138
    .line 139
    aput-object v13, v1, v2

    .line 140
    .line 141
    const/16 v2, 0xd

    .line 142
    .line 143
    aput-object v14, v1, v2

    .line 144
    .line 145
    const/16 v2, 0xe

    .line 146
    .line 147
    aput-object v15, v1, v2

    .line 148
    .line 149
    const/16 v2, 0xf

    .line 150
    .line 151
    aput-object v16, v1, v2

    .line 152
    .line 153
    const/16 v2, 0x10

    .line 154
    .line 155
    aput-object v17, v1, v2

    .line 156
    .line 157
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 162
    .line 163
    .line 164
    return-object v0
.end method
