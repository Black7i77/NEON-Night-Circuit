const fs=require('fs'),vm=require('vm'),assert=require('assert');
const html=fs.readFileSync(require('path').join(__dirname,'../app/src/main/assets/index.html'),'utf8'),core=html.split('/* CORE BEGIN */')[1].split('/* CORE END */')[0];
let env={clamp:(v,a,b)=>Math.max(a,Math.min(b,v)),ZONES:[1,2,3,4],Math};
vm.createContext(env);vm.runInContext(core+'\nglobalThis.Runner=Runner;',env);
const Runner=env.Runner, rng=()=>.42;
let g=new Runner({armor:2,capacitor:2,magnet:2},rng);
assert.equal(g.hull,5);assert.equal(g.charge,65);assert.equal(g.magnetLength,13);
g.move(1);for(let i=0;i<16;i++)g.step(.03);assert(g.lane>.95);g.move(1);assert.equal(g.targetLane,1);
function one(g,t,l=g.targetLane,z=0){g.objects=[{type:t,lane:l,z,checked:false}];g.nextRow=100;g.step(.01)}
g=new Runner({},rng);g.objects=[];g.lane=g.targetLane=0;
one(g,'shard');assert.equal(g.shards,1);assert(g.score>50);assert(g.charge>26);
one(g,'shield');assert.equal(g.shield,true);
one(g,'drone');assert.equal(g.shield,false);assert.equal(g.hull,3);
g.immune=0;one(g,'barrier');assert.equal(g.hull,2);
g.immune=0;one(g,'barrier');assert.equal(g.hull,1);
g.immune=0;one(g,'drone');assert.equal(g.hull,0);assert(g.dead);
g=new Runner({},rng);g.objects=[];g.charge=100;assert(g.activate());assert(!g.activate());one(g,'barrier');assert.equal(g.hull,3);assert(g.events.some(e=>e.type==='phase'));
g=new Runner({magnet:2},rng);one(g,'magnet');assert(g.magnet>12.9);one(g,'shard',1,100);assert.equal(g.shards,1);
g=new Runner({},rng);g.time=60;for(let i=0;i<200;i++){g.objects=[];g.spawnRow();let hazards=g.objects.filter(o=>o.type==='barrier'||o.type==='drone');let rewards=g.objects.filter(o=>!['barrier','drone'].includes(o.type));assert(hazards.length>=1&&hazards.length<=2);assert(!hazards.some(h=>rewards.some(r=>r.lane===h.lane)))}
g=new Runner({},rng);g.nextRow=10000;g.objects=[];for(let i=0;i<4000;i++)g.step(.025);assert(g.sector>1&&g.distance>2000&&g.speed>=580);
console.log('PASS: lane steering, fair rows, shard/score/charge, hull/shield, magnet and boost, death, progression and permanent upgrade effects.');
