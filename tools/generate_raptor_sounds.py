import math, os, subprocess, wave
import numpy as np
root = "src/main/resources/assets/dinohorror"
os.makedirs(root + "/sounds", exist_ok=True)
rate = 22050
rng = np.random.default_rng(42)

def save(name, samples):
    samples = np.clip(samples, -1, 1)
    wav = root + "/sounds/" + name + ".wav"
    ogg = root + "/sounds/" + name + ".ogg"
    pcm = (samples * 32767).astype("<i2")
    with wave.open(wav, "wb") as w:
        w.setnchannels(1); w.setsampwidth(2); w.setframerate(rate); w.writeframes(pcm.tobytes())
    subprocess.run(["ffmpeg", "-y", "-loglevel", "error", "-i", wav, "-c:a", "libvorbis", "-q:a", "5", ogg], check=True)
    os.remove(wav)

# Low, rough, descending throat growl with layered formants.
t = np.arange(int(rate * 1.65)) / rate
env = np.minimum(1, t*9) * np.minimum(1, (1.65-t)*3)
freq = 92 - 28*t/1.65 + 8*np.sin(2*np.pi*3.2*t)
phase = 2*np.pi*np.cumsum(freq)/rate
growl = (np.sin(phase) + .38*np.sin(2*phase+0.4) + .18*np.sin(3*phase)) * env
growl += .11*rng.normal(0,1,len(t))*env
save("raptor_growl", growl*.65)

# Sharp, audible predator hiss: high-pass broadband breath with a rasping
# upper-mid layer and two deliberate exhalation pulses. A moving-average
# low-pass is subtracted (not used alone), otherwise the result is a dull rumble.
n = int(rate*1.35); t = np.arange(n)/rate
noise = rng.normal(0,1,n)
kernel = np.ones(36)/36
low = np.convolve(noise,kernel,mode="same")
high = noise - low
rasp = np.sin(2*np.pi*(1850 + 420*np.sin(2*np.pi*3.1*t))*t)
pulse = np.maximum(0, np.sin(2*np.pi*1.15*t + .25))**1.8
attack = np.clip(t/.055,0,1)
release = np.clip((1.35-t)/.22,0,1)
env = attack*release*(.38 + .62*pulse)
hiss = (high*.82 + rasp*.11 + rng.normal(0,.12,n))*env
save("raptor_hiss", hiss*1.65)

# Heavy clawed footfall: short low thump + gritty transient.
n = int(rate*.28); t = np.arange(n)/rate
env = np.exp(-t*19)
step = .8*np.sin(2*np.pi*(78-35*t)*t)*env + .22*rng.normal(0,1,n)*np.exp(-t*35)
save("raptor_step", step*.8)
print("Generated three distinct OGG sound effects")
