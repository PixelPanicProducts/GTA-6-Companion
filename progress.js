function stats(){
 const root=$('stats');root.replaceChildren();
 const h=document.createElement('h2');h.textContent='Dein Fortschritt';root.append(h);
 const note=document.createElement('p');note.textContent='Nur erfasste Fundorte aus dem Guide, nicht der gesamte GTA-Spielstand.';root.append(note);
 for(const category of ['Gesamt',...new Set(markers.map(m=>m[1]))]){
 const items=markers.map((m,i)=>({m,i})).filter(x=>category==='Gesamt'||x.m[1]===category);
 const count=items.filter(x=>done[x.i]).length;
 const box=document.createElement('div');box.className='panel';
 const title=document.createElement('b');title.textContent=category+' · '+count+'/'+items.length+' ('+Math.round(100*count/Math.max(1,items.length))+' %)';box.append(title);
 const bar=document.createElement('progress');bar.max=items.length||1;bar.value=count;bar.style.cssText='display:block;width:100%;margin:12px 0;accent-color:#e5a181';box.append(bar);
 if(category!=='Gesamt'){const details=document.createElement('details');const summary=document.createElement('summary');summary.textContent='Einträge anzeigen';details.append(summary);
 for(const {m,i} of items){const label=document.createElement('label');label.style.cssText='display:flex;align-items:center;gap:8px;margin:10px 0';const check=document.createElement('input');check.type='checkbox';check.checked=!!done[i];check.onchange=()=>{done[i]=check.checked;localStorage.setItem('leonida-progress',JSON.stringify(done));draw();stats();};label.append(check,document.createTextNode(m[0]));details.append(label);}box.append(details);}
 root.append(box);
 }
}
