# apacut-ai-tools-manager
<!DOCTYPE html>
<html lang="id">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>APACUT AI TOOLS MANAGER</title>
<style>
*{box-sizing:border-box}
body{
 margin:0;background:#090e1b;color:#fff;
 font-family:Arial,sans-serif;padding-bottom:85px
}
header{
 padding:22px 18px;background:#111b30;
 border-bottom:1px solid #263653
}
.brand{color:#55d9ff;font-size:21px;font-weight:800}
.sub{color:#aab8ce;font-size:12px;margin-top:6px}
main{padding:18px;max-width:600px;margin:auto}
h2{font-size:19px}
.profile{
 background:linear-gradient(120deg,#173d62,#17213c);
 padding:18px;border-radius:16px;margin-bottom:20px
}
.profile small{color:#b8d9ee}
.profile h2{margin:8px 0}
.status{color:#60e5b0;font-size:12px}
.section-title{font-size:16px;margin:22px 0 12px}
.grid{
 display:grid;grid-template-columns:1fr 1fr;gap:12px
}
.service{
 background:#151f32;border:1px solid #283b59;
 border-radius:15px;padding:16px 12px;
 min-height:145px
}
.service .symbol{font-size:30px}
.service h3{font-size:15px;margin:12px 0 6px}
.service p{font-size:11px;color:#aab8ce;min-height:27px}
button{
 border:0;border-radius:9px;padding:11px;
 background:#1aa9dc;color:white;font-weight:bold;
 width:100%;font-size:12px
}
.secondary{
 background:#202d43;border:1px solid #354967;
 margin-top:10px
}
.menu{
 background:#151f32;border:1px solid #283b59;
 border-radius:13px;padding:17px;margin-bottom:11px
}
.menu button{margin-top:12px}
footer{
 position:fixed;bottom:0;left:0;right:0;
 background:#111b30;border-top:1px solid #293b56;
 display:flex;justify-content:space-around;
 padding:13px 4px
}
footer button{
 background:none;color:#9eacc3;width:25%;
 padding:7px 2px;font-size:11px
}
footer button.active{color:#4bd5ff}
input{
 width:100%;padding:13px;background:#0b1424;
 border:1px solid #354967;border-radius:9px;
 color:white;margin:8px 0
}
.page{display:none}
.page.active{display:block}
</style>
</head>
<body>

<header>
 <div class="brand">APACUT MAIDI</div>
 <div class="sub">AI TOOLS MANAGER • VERSION 1.3.4</div>
</header>

<main>

<section class="page active" id="home">
 <div class="profile">
  <small>SELAMAT DATANG</small>
  <h2 id="welcome">APACUT CREATOR</h2>
  <div class="status">● AI TOOLS MANAGER</div>
  <p class="sub">Satu tempat untuk mengelola layanan AI.</p>
 </div>

 <div class="section-title">LAYANAN AI KAMU</div>
 <div class="grid">

  <div class="service">
   <div class="symbol">🎬</div>
   <h3>Muse AI</h3>
   <p>AI Video Creator</p>
   <button onclick="openService('Muse AI')">BUKA LAYANAN</button>
  </div>

  <div class="service">
   <div class="symbol">🌊</div>
   <h3>Google Flow</h3>
   <p>AI Video Production</p>
   <button onclick="openService('Google Flow')">BUKA LAYANAN</button>
  </div>

  <div class="service">
   <div class="symbol">🤖</div>
   <h3>Claude AI</h3>
   <p>AI Assistant</p>
   <button onclick="openService('Claude AI')">BUKA LAYANAN</button>
  </div>

  <div class="service">
   <div class="symbol">✨</div>
   <h3>Dola AI</h3>
   <p>AI Assistant</p>
   <button onclick="openService('Dola AI')">BUKA LAYANAN</button>
  </div>

 </div>
 <div class="section-title">PENGELOLAAN</div>
 <div class="menu">
  <b>👤 Kelola Akun</b>
  <p class="sub">Atur akun layanan AI kamu.</p>
  <button onclick="showPage('accounts')">KELOLA AKUN</button>
 </div>
 <div class="menu">
  <b>⚙️ Lisensi & Setelan</b>
  <p class="sub">Informasi aplikasi dan pengaturan.</p>
  <button onclick="showPage('settings')">BUKA SETELAN</button>
 </div>
</section>

<section class="page" id="accounts">
 <h2>👤 Kelola Akun</h2>
 <p class="sub">Pengaturan akun layanan AI.</p>
 <div id="accountList"></div>
 <div class="menu">
  <b>Tambah nama akun</b>
  <input id="accountName" placeholder="Masukkan nama akun">
  <button onclick="addAccount()">TAMBAH AKUN</button>
 </div>
 <button class="secondary" onclick="showPage('home')">KEMBALI</button>
</section>

<section class="page" id="settings">
 <h2>⚙️ Lisensi & Setelan</h2>
 <div class="menu">
  <b>APACUT AI TOOLS MANAGER</b>
  <p class="sub">Versi aplikasi: V1.3.4</p>
  <p class="status">Lisensi referensi: hingga 26 Desember 2026</p>
 </div>
 <div class="menu">
  <b>Pengaturan Profil</b>
  <input id="profileName" placeholder="Nama pengguna">
  <button onclick="saveProfile()">SIMPAN PROFIL</button>
 </div>
 <button class="secondary" onclick="showPage('home')">KEMBALI</button>
</section>

<section class="page" id="service">
 <h2 id="serviceTitle">Layanan AI</h2>
 <div class="menu">
  <b>Akun layanan</b>
  <p class="sub" id="serviceAccount">Belum ada akun dipilih</p>
  <button onclick="showPage('accounts')">GANTI AKUN</button>
  <button class="secondary" onclick="showPage('settings')">PENGATURAN</button>
 </div>
 <button class="secondary" onclick="showPage('home')">KEMBALI KE BERANDA</button>
</section>

</main>

<footer>
 <button class="active" id="navhome" onclick="showPage('home')">⌂<br>Beranda</button>
 <button id="navaccounts" onclick="showPage('accounts')">👤<br>Akun</button>
 <button id="navsettings" onclick="showPage('settings')">⚙<br>Setelan</button>
</footer>

<script>
let accounts={};
let selectedService="";

function showPage(id){
 document.querySelectorAll('.page').forEach(p=>{
  p.classList.remove('active');
 });
 document.getElementById(id).classList.add('active');
 document.querySelectorAll('footer button').forEach(b=>{
  b.classList.remove('active');
 });
 if(id==="home")navhome.classList.add('active');
 if(id==="accounts")navaccounts.classList.add('active');
 if(id==="settings")navsettings.classList.add('active');
}

function openService(name){
 selectedService=name;
 serviceTitle.innerText=name;
 serviceAccount.innerText=
 accounts[name] || "Belum ada akun dipilih";
 showPage('service');
}

function addAccount(){
 let name=accountName.value.trim();
 if(!name)return alert("Masukkan nama akun.");
 if(!selectedService){
  selectedService="Muse AI";
 }
 accounts[selectedService]=name;
 accountName.value="";
 renderAccounts();
 alert("Nama akun berhasil ditambahkan.");
}

function renderAccounts(){
 accountList.innerHTML="";
 ["Muse AI","Google Flow","Claude AI","Dola AI"].forEach(s=>{
  let d=document.createElement("div");
  d.className="menu";
  d.innerHTML="<b>"+s+"</b><p class='sub'></p>";
  d.querySelector("p").textContent=
   accounts[s] || "Belum ada akun";
  accountList.appendChild(d);
 });
}

function saveProfile(){
 let name=profileName.value.trim();
 if(!name)return alert("Masukkan nama.");
 welcome.innerText=name;
 alert("Nama profil diperbarui.");
}
renderAccounts();
</script>

</body>
</html>
